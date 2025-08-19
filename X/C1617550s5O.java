package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget;
import com.bytedance.android.livesdkapi.publicscreen.IPublicScreenBottomListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617550s5O {
    public final List<C0ADX> LIZ;
    public final ViewGroup LIZIZ;
    public final HashMap<AbsPublicScreenBottomWidget, C1617590s5S> LIZJ;
    public AbstractC1617570s5Q LIZLLL;
    public final String[] LJ;
    public final ArrayList<String> LJFF;
    public boolean LJI;

    public final void LIZ() {
        String str;
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("total widget count:");
        sb.append(this.LIZJ.size());
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        for (final Map.Entry<AbsPublicScreenBottomWidget, C1617590s5S> entry : this.LIZJ.entrySet()) {
            Iterator<T> it = this.LIZ.iterator();
            while (true) {
                str = null;
                if (it.hasNext()) {
                    next = it.next();
                    String str2 = ((C0ADX) next).b;
                    if (str2 != null && str2.equals(entry.getKey().getBusinessName())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0ADX c0adx = (C0ADX) next;
            if (c0adx != null) {
                str = c0adx.e;
            }
            C1617590s5S value = entry.getValue();
            IPublicScreenBottomListener iPublicScreenBottomListener = new IPublicScreenBottomListener() { // from class: X.0s5P
                @Override // com.bytedance.android.livesdkapi.publicscreen.IPublicScreenBottomListener
                public final void onFail() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load ");
                    sb2.append(entry.getKey().getBusinessName());
                    sb2.append(" error");
                    ALogger.e("PSBottomWidget", StringBuilderCache.release(sb2));
                }
            };
            value.getClass();
            if (!value.d) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(value.a.getBusinessName());
                sb2.append(" onInit");
                ALogger.i("PSBottomWidget", StringBuilderCache.release(sb2));
                value.a.onInit(str, iPublicScreenBottomListener);
                value.d = true;
            }
            entry.getValue().onLoad();
        }
    }

    public final void LIZIZ(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof AbsPublicScreenBottomWidget) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((AbsPublicScreenBottomWidget) widget).getBusinessName());
            sb.append(" request dismiss");
            ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
            C1617590s5S c1617590s5S = this.LIZJ.get(widget);
            if (c1617590s5S != null) {
                c1617590s5S.onViewWillDetach();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
                c1617590s5S.onViewDetached();
            }
        }
    }

    public C1617550s5O(List<C0ADX> cardInfo, ViewGroup container) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = cardInfo;
        this.LIZIZ = container;
        this.LIZJ = new HashMap<>();
        this.LJ = new SSettingKey<String[]>() { // from class: X.0s5X
            {
                String[] strArr = {"livehead_goods_guide"};
                String[] strArr2 = {"livehead_goods_guide"};
            }
        }.getValue();
        this.LJFF = new ArrayList<>();
        Iterator<C0ADX> it = cardInfo.iterator();
        while (it.hasNext()) {
            String str = it.next().b;
            if (str != null) {
                this.LJFF.add(str);
            }
        }
    }
}

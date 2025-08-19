package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExpV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1305930jym extends AbsPagerAdapter {
    public final ArrayList<Aweme> a;

    public abstract InterfaceC1306000jyt LJJI(int i, View view);

    public boolean LJJIFFI(int i, InterfaceC1306000jyt interfaceC1306000jyt) {
        return interfaceC1306000jyt == null;
    }

    public abstract int LJJII();

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1305930jym(Context context) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
    }

    public final Aweme getItem(int i) {
        if (i >= 0 && i < getCount()) {
            return this.a.get(i);
        }
        return null;
    }

    public final void setData(List<? extends Aweme> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.a.clear();
        this.a.addAll(newList);
        notifyDataSetChanged();
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final void unbindView(View view) {
        InterfaceC1306000jyt interfaceC1306000jyt;
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.z7n);
        }
        if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
            interfaceC1306000jyt.unBind();
        }
    }

    public final View LJJ(ViewGroup viewGroup) throws Throwable {
        Context context;
        int iLJJII = LJJII();
        if (TeenColdLaunchOptExpV2.INSTANCE.getEnable()) {
            C1305710jyQ c1305710jyQ = (C1305710jyQ) Nita.INSTANCE.getNitaView("TeenCommonFeedNitaView");
            if (ArraysKt___ArraysKt.contains(c1305710jyQ.layoutResIds(), iLJJII)) {
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                } else {
                    context = null;
                }
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                return AbsGlobalNitaView.getReuseViewWithActvity$default(c1305710jyQ, iLJJII, (Activity) context, false, 4, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mInflater, iLJJII, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mInflater, iLJJII, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Object tag;
        InterfaceC1306000jyt interfaceC1306000jyt;
        String aid;
        String aid2;
        View view;
        Intrinsics.checkNotNullParameter(any, "any");
        if ((any instanceof View) && (view = (View) any) != null) {
            tag = view.getTag(R.id.z7n);
        } else {
            tag = null;
        }
        if (tag instanceof InterfaceC1306000jyt) {
            interfaceC1306000jyt = (InterfaceC1306000jyt) tag;
        } else {
            interfaceC1306000jyt = null;
        }
        int count = getCount();
        for (int i = 0; i < count; i++) {
            Aweme item = getItem(i);
            if (interfaceC1306000jyt != null) {
                if (item != null) {
                    aid = item.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme = interfaceC1306000jyt.getAweme();
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid, aid2)) {
                    return i;
                }
            }
        }
        return -2;
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        Object tag;
        InterfaceC1306000jyt interfaceC1306000jytLJJI;
        if (view != null) {
            tag = view.getTag(R.id.z7n);
        } else {
            tag = null;
        }
        if (tag instanceof InterfaceC1306000jyt) {
            interfaceC1306000jytLJJI = (InterfaceC1306000jyt) tag;
        } else {
            interfaceC1306000jytLJJI = null;
        }
        if (LJJIFFI(i, interfaceC1306000jytLJJI)) {
            if (view != null) {
                view.setTag(R.id.z7n, null);
            }
            view = LJJ(viewGroup);
            interfaceC1306000jytLJJI = LJJI(i, view);
            view.setTag(R.id.z7n, interfaceC1306000jytLJJI);
        } else if (view == null) {
            view = LJJ(viewGroup);
        }
        if (interfaceC1306000jytLJJI != null) {
            interfaceC1306000jytLJJI.bind(getItem(i), i);
        }
        return view;
    }
}

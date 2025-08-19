package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftNitaViewInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637810sc4 implements C07VH {
    public final Context a;
    public final C406640FqF b;
    public boolean c;
    public AsyncLayoutInflater d;
    public Typeface e;
    public final HashMap<GiftNitaViewInfo, ArrayList<View>> f;

    @Override // X.C07VH
    public final void onStop() {
        this.f.clear();
        this.e = null;
        this.c = false;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c = true;
        this.d = new AsyncLayoutInflater(this.a);
        this.f.put(GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V3, new ArrayList<>());
        this.f.put(GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V3_PK, new ArrayList<>());
        this.f.put(GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V2_LANDSCAPE_SPLIT, new ArrayList<>());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jank opt config: ");
        sb.append(this.b);
        C21223317um.LIZJ(4, "GiftTrayPreInflateService", StringBuilderCache.release(sb), null);
    }

    public C1637810sc4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = (C406640FqF) C1638650sdQ.LIZLLL.getValue(null, C1638650sdQ.LIZ[2]);
        this.f = new HashMap<>();
    }

    public final Typeface LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface typeface = this.e;
        if (typeface != null) {
            return typeface;
        }
        try {
            this.e = Typeface.createFromAsset(context.getAssets(), "font/ttlive_base_gift_combo_font.ttf");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.gif64", "gicom15fon", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load font asset exception: ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "GiftTrayPreInflateService", StringBuilderCache.release(sb), null);
        }
        return this.e;
    }

    public final void LIZJ(final GiftNitaViewInfo viewInfo) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        ArrayList<View> arrayList = this.f.get(viewInfo);
        if (arrayList == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported type: ");
            sb.append(viewInfo);
            C21223317um.LIZJ(4, "GiftTrayPreInflateService", StringBuilderCache.release(sb), null);
            return;
        }
        if (arrayList.size() >= 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cache is already full: ");
            sb2.append(viewInfo);
            C21223317um.LIZJ(4, "GiftTrayPreInflateService", StringBuilderCache.release(sb2), null);
            return;
        }
        AsyncLayoutInflater asyncLayoutInflater = this.d;
        if (asyncLayoutInflater != null) {
            asyncLayoutInflater.inflate(viewInfo.getResId(), new LinearLayout(this.a), new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0sc5
                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final /* synthetic */ void onCancel(int i) {
                    AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                }

                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C1637810sc4 c1637810sc4 = this.LIZ;
                    if (!c1637810sc4.c) {
                        C21223317um.LIZJ(4, "GiftTrayPreInflateService", "service not alive", null);
                        return;
                    }
                    ArrayList<View> arrayList2 = c1637810sc4.f.get(viewInfo);
                    if (arrayList2 != null) {
                        GiftNitaViewInfo giftNitaViewInfo = viewInfo;
                        if (arrayList2.size() < 2) {
                            arrayList2.add(view);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("async inflate success ");
                            sb3.append(giftNitaViewInfo);
                            C21223317um.LIZJ(4, "GiftTrayPreInflateService", StringBuilderCache.release(sb3), null);
                            return;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("async inflate success but cache is already full: ");
                        sb4.append(giftNitaViewInfo);
                        C21223317um.LIZJ(4, "GiftTrayPreInflateService", StringBuilderCache.release(sb4), null);
                    }
                }
            });
        }
    }

    public final void LIZIZ(ViewGroup parent, GiftNitaViewInfo viewInfo) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        ArrayList<View> arrayList = this.f.get(viewInfo);
        if (arrayList != null && (!arrayList.isEmpty())) {
            View viewRemove = arrayList.remove(0);
            Intrinsics.checkNotNullExpressionValue(viewRemove, "removeAt(...)");
            parent.addView(viewRemove);
        } else {
            C21223317um.LIZJ(6, "initTrayView no cache, do normal inflate", null, null);
            LayoutInflater.from(parent.getContext()).inflate(viewInfo.getResId(), parent);
        }
    }
}

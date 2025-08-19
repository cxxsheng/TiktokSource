package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.161L, reason: invalid class name */
/* loaded from: classes38.dex */
public class C161L extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final Context a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final View h;
    public final RemoteImageView i;
    public final DmtTextView j;
    public final TextView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public PoiStruct f4223m;
    public String n;
    public int o;
    public boolean p;
    public final int q;
    public final boolean r;
    public C161R s;

    /* renamed from: t, reason: collision with root package name */
    public int f4224t;

    public final boolean i2() {
        int i = this.q;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final void j2(TextView textView) {
        String simpleAddr;
        String extraInfo;
        Address address = this.f4223m.address;
        if (address != null) {
            simpleAddr = address.getSimpleAddr();
            extraInfo = this.f4223m.address.getExtraInfo();
        } else {
            simpleAddr = "";
            extraInfo = "";
        }
        if (!TextUtils.isEmpty(extraInfo)) {
            textView.setText(extraInfo);
            textView.setVisibility(0);
        } else if (!TextUtils.isEmpty(simpleAddr)) {
            textView.setText(simpleAddr);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        int id = view.getId();
        if (id == R.id.mbe) {
            PoiStruct poiStruct = this.f4223m;
            if (poiStruct != null) {
                poiStruct.put("keyword", this.n);
                this.f4223m.put("order", String.valueOf(this.o));
            }
            C161R c161r = this.s;
            if (c161r != null) {
                int i = this.o;
                PoiStruct poiStruct2 = this.f4223m;
                C08NB c08nb = ((C161M) c161r).LIZ.y;
                if (c08nb != null && poiStruct2 != null) {
                    c08nb.LJIIJJI(i, poiStruct2);
                }
            }
            EventBusWrapper.post(new C16JU(2, this.f4223m, this.f4224t));
            return;
        }
        if (id == R.id.r_h_res_0x7f0a78b3) {
            if (i2()) {
                return;
            }
            EventBusWrapper.post(new C16JU(1));
        } else {
            if (id != R.id.tr1 || NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            EventBusWrapper.post(new C16JU(3));
        }
    }

    public C161L(int i, View view, boolean z) {
        super(view);
        this.o = -1;
        this.a = view.getContext();
        this.q = i;
        this.r = z;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_h_res_0x7f0a78b3);
        this.j = dmtTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tr__res_0x7f0a81fa);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tr1);
        this.l = linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma__res_0x7f0a5360);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mba);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbc);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_k_res_0x7f0a52f2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbe);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t97);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t96);
        this.i = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t95);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01ac A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.ss.android.ugc.aweme.poi.model.PoiStruct r10, int r11, java.lang.String r12, java.lang.String r13, com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct r14) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C161L.h2(com.ss.android.ugc.aweme.poi.model.PoiStruct, int, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct):void");
    }
}

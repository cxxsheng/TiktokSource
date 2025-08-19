package X;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.161N, reason: invalid class name */
/* loaded from: classes38.dex */
public class C161N extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final View e;
    public final View f;
    public final TextView g;
    public final LinearLayout h;
    public PoiStruct i;
    public String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C161R f4225m;

    public C161N(View view) {
        super(view);
        this.k = -1;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbh);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma__res_0x7f0a5360);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_k_res_0x7f0a52f2);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbb);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbe);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_h_res_0x7f0a78b3);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tr__res_0x7f0a81fa);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tr1);
        this.h = linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        int id = view.getId();
        if (id == R.id.mbe) {
            PoiStruct poiStruct = this.i;
            if (poiStruct != null) {
                poiStruct.put("keyword", this.j);
                this.i.put("order", String.valueOf(this.k));
            }
            EventBusWrapper.post(new C16JU(2, this.i, 0));
            C161R c161r = this.f4225m;
            if (c161r != null) {
                int i = this.k;
                PoiStruct poiStruct2 = this.i;
                C08NB c08nb = ((C161M) c161r).LIZ.y;
                if (c08nb != null && poiStruct2 != null) {
                    c08nb.LJIIJJI(i, poiStruct2);
                    return;
                }
                return;
            }
            return;
        }
        if (id == R.id.r_h_res_0x7f0a78b3) {
            EventBusWrapper.post(new C16JU(1));
        } else {
            if (id != R.id.tr1 || NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            EventBusWrapper.post(new C16JU(3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.ss.android.ugc.aweme.poi.model.PoiStruct r5, int r6, java.lang.String r7, java.lang.String r8) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            r4.k = r6
            r4.i = r5
            r4.j = r7
            android.widget.TextView r1 = r4.b
            java.lang.String r0 = r5.getPoiName()
            r1.setText(r0)
            int r1 = r5.getWithRecommendTag()
            r0 = 1
            r2 = 0
            r3 = 8
            if (r1 != r0) goto L6f
            android.widget.TextView r0 = r4.c
            r0.setVisibility(r2)
        L21:
            if (r6 != 0) goto L61
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r7)
            if (r0 == 0) goto L61
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r8)
            if (r0 != 0) goto L61
            android.widget.LinearLayout r0 = r4.h
            r0.setVisibility(r2)
            android.widget.TextView r0 = r4.g
            r0.setText(r8)
            X.16JU r1 = new X.16JU
            r0 = 4
            r1.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
        L42:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r7)
            if (r0 == 0) goto L69
            boolean r0 = r4.l
            if (r0 == 0) goto L69
            android.view.View r0 = r4.f
            r0.setVisibility(r2)
        L51:
            android.widget.TextView r0 = r4.a
            r0.setVisibility(r3)
            android.view.View r0 = r4.d
            r0.setVisibility(r3)
            android.view.View r0 = r4.e
            r0.setVisibility(r2)
            return
        L61:
            android.widget.LinearLayout r0 = r4.h
            r0.setVisibility(r3)
            if (r6 != 0) goto L69
            goto L42
        L69:
            android.view.View r0 = r4.f
            r0.setVisibility(r3)
            goto L51
        L6f:
            android.widget.TextView r0 = r4.c
            r0.setVisibility(r3)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C161N.h2(com.ss.android.ugc.aweme.poi.model.PoiStruct, int, java.lang.String, java.lang.String):void");
    }
}

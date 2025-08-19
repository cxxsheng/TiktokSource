package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.anchor.poi.ui.RotationCircleProgressView;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.16Xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20832116Xc extends C20832216Xd {
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public PoiStruct f4297m;
    public C1490100olp n;
    public boolean o;
    public String p;
    public boolean q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4298t;
    public int u;
    public String v;
    public final RotationCircleProgressView w;

    @Override // X.C20832216Xd
    public int getLayoutID() {
        return R.layout.__res_0x7f0d292d;
    }

    public final String getCreationId() {
        return this.p;
    }

    public final void LIZ() {
        this.j.setClickable(false);
        getIconRight().setDuplicateParentStateEnabled(true);
    }

    public final void LIZIZ() {
        if (!this.q && this.f4297m == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
            eventMapBuilderNewBuilder.appendParam("tag_related_type", this.r);
            eventMapBuilderNewBuilder.appendParam("banner_id", this.s);
            if (TextUtils.equals("challenge", this.r)) {
                eventMapBuilderNewBuilder.appendParam("tag_id", this.f4298t);
            }
            if (this.u == 1) {
                eventMapBuilderNewBuilder.appendParam("fence_type", "travel");
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("show_poi_event", mapBuilder);
            this.q = true;
        }
    }

    public final void LIZJ() {
        String string;
        C968870bD8 c968870bD8LIZ;
        PoiStruct poiStruct = this.f4297m;
        String strLIZLLL = null;
        if (poiStruct != null) {
            string = poiStruct.poiName;
        } else {
            string = null;
        }
        C1490100olp c1490100olp = this.n;
        if (c1490100olp != null && (c968870bD8LIZ = c1490100olp.LIZ()) != null) {
            strLIZLLL = c968870bD8LIZ.LIZLLL();
        }
        String str = this.v;
        if (!C041T.LIZ(string)) {
            if (C041T.LIZ(strLIZLLL)) {
                string = strLIZLLL;
            } else if (C041T.LIZ(str)) {
                string = str;
            } else {
                string = getContext().getString(R.string.__res_0x7f1102e9);
            }
        }
        setTitle(string);
        TimonTransmit.android_view_View_post(this.c, new RunnableC20833816Xt(this));
        setContentDescriptionInfo(string);
    }

    public final void setCreationId(String str) {
        this.p = str;
    }

    public final void setDefaultTitleText(String str) {
        this.v = str;
        LIZJ();
    }

    private final void setContentDescriptionInfo(final String str) {
        C0HHR.LJ(this, new C0T9N() { // from class: X.16Xv
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                accessibilityNodeInfoCompat.setContentDescription(str);
                accessibilityNodeInfoCompat.setEnabled(view.isEnabled());
            }
        });
    }

    @Override // X.C20832216Xd
    public void setTextHighlight(boolean z) {
        int i;
        if (z) {
            i = R.color.TextPrimary;
        } else {
            i = R.color.__res_0x7f060198;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
        this.c.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.g.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            getIconRight().setVisibility(8);
            RotationCircleProgressView rotationCircleProgressView = this.w;
            if (rotationCircleProgressView != null) {
                rotationCircleProgressView.setVisibility(0);
                return;
            }
            return;
        }
        getIconRight().setVisibility(0);
        RotationCircleProgressView rotationCircleProgressView2 = this.w;
        if (rotationCircleProgressView2 == null) {
            return;
        }
        rotationCircleProgressView2.setVisibility(8);
    }

    public final void LJFF(AnchorTransData anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.l.setVisibility(8);
        setTextHighlight(true);
        setSingleLine(true);
        UrlModel anchorIcon = anchor.getAnchorIcon();
        if (anchorIcon != null) {
            FrescoHelper.LJIIJJI(anchorIcon, getLeftDrawableView());
        }
        setTitle(anchor.getTitle());
        setContentDescriptionInfo(anchor.getTitle());
        setDrawableRight(R.drawable.__res_0x7f084d82);
    }

    @Override // X.C20832216Xd, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.LocationSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_LocationSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20832116Xc(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setId(R.id.t7__res_0x7f0a8477);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.shortvideo.ui.LocationSettingItem.<init>()");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tr__res_0x7f0a81f9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.w = (RotationCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tsp);
        AccountProxyService.userService().getCurUser();
        setTitle(R.string.__res_0x7f1102e9);
        setContentDescriptionInfo(context.getString(R.string.__res_0x7f1102e9));
        TimonTransmit.android_view_View_post(this.c, new RunnableC20833816Xt(this));
        setDrawableLeft(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084d67));
        getIconRight().setDuplicateParentStateEnabled(true);
        setSubtitle((String) null);
        LIZLLL(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPoiList(X.C1490100olp r6) {
        /*
            r5 = this;
            android.widget.TextView r1 = r5.l
            r0 = 8
            r1.setVisibility(r0)
            r4 = 1
            r5.setSingleLine(r4)
            X.0bD8 r1 = r6.LIZ()
            r3 = 0
            if (r1 == 0) goto L4c
            java.util.List r0 = r1.LIZIZ()
            if (r0 == 0) goto L41
            int r0 = r0.size()
        L1c:
            android.content.Context r2 = r5.getContext()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r3] = r0
            r0 = 2131847607(0x7f1169b7, float:1.9328696E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r5.setSubtitle(r0)
            android.content.Context r1 = r5.getContext()
            r0 = 2131250583(0x7f084d97, float:1.8117788E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r5.setDrawableLeft(r0)
            return
        L41:
            java.util.List r0 = r1.LIZJ()
            if (r0 == 0) goto L4c
            int r0 = r0.size()
            goto L1c
        L4c:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20832116Xc.setPoiList(X.0olp):void");
    }

    public final void LJ(PoiStruct poiStruct, C1490100olp c1490100olp) {
        this.f4297m = poiStruct;
        this.n = c1490100olp;
        setTextHighlight(true);
        if (c1490100olp != null) {
            setPoiList(c1490100olp);
        } else {
            int i = 8;
            if (poiStruct != null) {
                this.l.setVisibility(8);
                setSingleLine(true);
                setDrawableLeft(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084d67));
                LIZJ();
            } else {
                if (this.o) {
                    i = 0;
                }
                this.l.setVisibility(i);
                if (this.o) {
                    LIZIZ();
                }
                setSingleLine(false);
                setSubtitle((String) null);
                setDrawableLeft(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084d67));
                LIZLLL(false);
            }
        }
        LIZJ();
    }
}

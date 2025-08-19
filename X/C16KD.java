package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16KD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16KD extends BulletContainerView {
    public boolean a;
    public String b;
    public BulletContext c;
    public HashMap<String, Object> d;
    public volatile boolean e;
    public boolean f;
    public String g;

    public final String getPageTag() {
        return this.g;
    }

    public final void LJJ() {
        Uri uriLIZ;
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.a) {
            uriLIZ = Uri.parse(this.b);
        } else {
            Uri uri = Uri.parse(this.b);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "poi_choose_page");
            HashMap<String, Object> map = this.d;
            Object obj = null;
            if (map != null) {
                obj = map.get("creation_id");
            }
            if ((obj instanceof String) && obj != null) {
                linkedHashMap.put("creation_id", obj);
            }
            Intrinsics.checkNotNull(uri);
            uriLIZ = C028K.LIZ(true, linkedHashMap, uri);
        }
        Intrinsics.checkNotNull(uriLIZ);
        loadUri(uriLIZ, null, this.c, null, new IBulletLifeCycle.Base() { // from class: X.16KE
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                super.onLoadUriSuccess(uri2, iKitViewService);
                this.a.e = true;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri2, e);
                this.a.e = false;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16KD(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
        this.g = "";
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ly.SelectPoiBulletView", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_lynx_SelectPoiBulletView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.render.BlenderBaseLynxViewType;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282721EGl extends FrameLayout {
    public final Context a;
    public final C1EGP b;
    public ISlcElement c;
    public AnnieXLynxView d;
    public final C1EGI e;
    public final InterfaceC2282811EGu f;
    public final C1EGO g;
    public final boolean h;
    public boolean i;

    public final AnnieXLynxView getView() {
        return getLynxView();
    }

    public final AnnieXLynxView getLynxView() {
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            return annieXLynxView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lynxView");
        return null;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (!this.h) {
            super.requestLayout();
        } else {
            if (this.i) {
                return;
            }
            super.requestLayout();
        }
    }

    public final boolean LIZ() {
        Object obj;
        Map<String, Object> attr;
        ISlcElement iSlcElement = this.c;
        if (iSlcElement != null && (attr = iSlcElement.getAttr()) != null) {
            obj = attr.get("apply_main_url_view");
        } else {
            obj = null;
        }
        return Intrinsics.areEqual(obj, ProfileManager.VERSION);
    }

    private final String getSchema() throws JSONException {
        Map<String, Object> attr;
        Object obj;
        String string;
        String str;
        JSONObject queryItems;
        Object obj2 = null;
        if (LIZ()) {
            if (this.b.LIZIZ() != null) {
                str = "url";
            } else {
                str = null;
            }
            AnonymousClass0293 anonymousClass0293 = (AnonymousClass0293) this.b.getService(AnonymousClass0293.class);
            if (anonymousClass0293 != null && (queryItems = anonymousClass0293.getQueryItems()) != null) {
                obj2 = queryItems.get(str);
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            return (String) obj2;
        }
        ISlcElement iSlcElement = this.c;
        if (iSlcElement != null && (attr = iSlcElement.getAttr()) != null && (obj = attr.get("template_url")) != null && (string = obj.toString()) != null) {
            return string;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02f8 A[PHI: r3
      0x02f8: PHI (r3v13 boolean) = (r3v12 boolean), (r3v17 boolean) binds: [B:154:0x02f4, B:79:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02fe A[PHI: r3 r17
      0x02fe: PHI (r3v14 boolean) = (r3v13 boolean), (r3v16 boolean) binds: [B:157:0x02fa, B:87:0x0193] A[DONT_GENERATE, DONT_INLINE]
      0x02fe: PHI (r17v3 boolean) = (r17v2 boolean), (r17v5 boolean) binds: [B:157:0x02fa, B:87:0x0193] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:6:0x0013, B:8:0x0019, B:10:0x0021, B:12:0x002d, B:13:0x0031, B:15:0x003d, B:18:0x004e, B:20:0x0056, B:23:0x005d, B:25:0x0061, B:17:0x004a, B:26:0x0087, B:28:0x0093, B:29:0x0097, B:31:0x00a3, B:33:0x00ae, B:34:0x00b3, B:37:0x00c4, B:39:0x00cc, B:42:0x00d3, B:44:0x00d7, B:36:0x00c0), top: B:163:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1EGo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2282721EGl.LIZJ():void");
    }

    public final void setLynxView(AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "<set-?>");
        this.d = annieXLynxView;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.ren.ble1", "com_bytedance_android_blender_base_core_render_BlenderLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(ISlcElement element) {
        InterfaceC2282831EGw interfaceC2282831EGw;
        Intrinsics.checkNotNullParameter(element, "element");
        try {
            this.c = element;
            String schema = getSchema();
            if (schema.length() != 0 && (interfaceC2282831EGw = (InterfaceC2282831EGw) this.b.getService(InterfaceC2282831EGw.class)) != null) {
                AnnieXLynxView annieXLynxViewLJJIIZ = interfaceC2282831EGw.LJJIIZ(BlenderBaseLynxViewType.LynxView, this.a, schema);
                if (annieXLynxViewLJJIIZ != null) {
                    setLynxView(annieXLynxViewLJJIIZ);
                    String str = Logger.LIZ;
                    Logger.LJ("[framework][main lynx] lynx create, isMain:" + LIZ(), "CreateLynxView");
                    LIZJ();
                    addView(getLynxView());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble1", "clyv", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][block] createLynxView error", th);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.h) {
            super.onMeasure(i, i2);
            return;
        }
        this.i = true;
        super.onMeasure(i, i2);
        this.i = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2282721EGl(Context context, C1EGP blenderContext) {
        boolean zLIZ;
        InterfaceC2282691EGi interfaceC2282691EGiLJ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.a = context;
        this.b = blenderContext;
        this.e = (C1EGI) blenderContext.getService(C1EGI.class);
        this.f = (InterfaceC2282811EGu) blenderContext.getService(InterfaceC2282811EGu.class);
        this.g = (C1EGO) blenderContext.getService(C1EGO.class);
        C1EGS c1egsLJI = blenderContext.LJI();
        if (c1egsLJI != null && (interfaceC2282691EGiLJ = c1egsLJI.LJ()) != null) {
            zLIZ = interfaceC2282691EGiLJ.LIZ();
        } else {
            zLIZ = false;
        }
        this.h = zLIZ;
    }
}

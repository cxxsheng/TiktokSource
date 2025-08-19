package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.collect.guide.TriggerData;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.16VQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16VQ implements InterfaceC20787516Fy {
    public final String a;
    public final String b;
    public final C16VW c;
    public volatile boolean d;
    public volatile int e;
    public volatile boolean f;
    public AnonymousClass0968 g;

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        this.d = z;
        C16VW c16vw = this.c;
        if (c16vw != null) {
            c16vw.LJ(z);
        }
    }

    @Subscribe
    public final void pageEffectiveAction(C1490590omc event) {
        C16VW c16vw;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.b) && Intrinsics.areEqual(event.LIZIZ, "click") && (c16vw = this.c) != null) {
            c16vw.LJFF();
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String eventName, JSONObject params) {
        C16VW c16vw;
        C16VW c16vw2;
        C16VW c16vw3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zBooleanValue = false;
        switch (eventName.hashCode()) {
            case -1884524549:
                if (eventName.equals("goods_detail_collect_guide_trigger")) {
                    try {
                        String string = JSONObjectProtectorUtils.getString(params, "trace_session_id");
                        int iOptInt = params.optInt("style");
                        String string2 = JSONObjectProtectorUtils.getString(params, "anchor_view_id");
                        if (Intrinsics.areEqual(string, this.b) && (c16vw3 = this.c) != null) {
                            c16vw3.LJII(new TriggerData(string, iOptInt, string2));
                            break;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.biz.col.gu.eve5", "ojse", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parse trigger fail: ");
                        sb.append(e.getMessage());
                        interfaceC1918020zu1LIZ.log("EventRegister", StringBuilderCache.release(sb));
                        return;
                    }
                }
                break;
            case -478915491:
                if (eventName.equals("goods_detail_panel_show")) {
                    try {
                        if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString(params, "trace_session_id"), this.b)) {
                            Boolean boolLIZ = C439930H6u.LIZ(Integer.valueOf(params.optInt("is_show")));
                            if (boolLIZ != null && boolLIZ.booleanValue()) {
                                this.e++;
                            } else {
                                this.e = RangesKt___RangesKt.coerceAtLeast(0, this.e - 1);
                            }
                            if (this.e <= 0 && (c16vw2 = this.c) != null) {
                                c16vw2.LIZ();
                                break;
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.biz.col.gu.eve5", "ojse", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC1918020zu1 interfaceC1918020zu1LIZ2 = HostServiceUtilsKt.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parse panel fail: ");
                        sb2.append(e2.getMessage());
                        interfaceC1918020zu1LIZ2.log("EventRegister", StringBuilderCache.release(sb2));
                        return;
                    }
                }
                break;
            case 1545049679:
                if (eventName.equals("click_payment")) {
                    try {
                        if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString(params, "trace_session_id"), this.b) && (c16vw = this.c) != null) {
                            c16vw.LJIIIIZZ();
                            break;
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.lo.biz.col.gu.eve5", "ojse", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC1918020zu1 interfaceC1918020zu1LIZ3 = HostServiceUtilsKt.LIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parse pay fail: ");
                        sb3.append(e3.getMessage());
                        interfaceC1918020zu1LIZ3.log("EventRegister", StringBuilderCache.release(sb3));
                        return;
                    }
                }
                break;
            case 2034795442:
                if (eventName.equals("awe_favorite_goods_action")) {
                    try {
                        if (Intrinsics.areEqual(this.a, JSONObjectProtectorUtils.getString(params, "item_id"))) {
                            Boolean boolLIZ2 = C439930H6u.LIZ(Integer.valueOf(params.optInt("action")));
                            if (boolLIZ2 != null) {
                                zBooleanValue = boolLIZ2.booleanValue();
                            }
                            this.f = zBooleanValue;
                            C16VW c16vw4 = this.c;
                            if (c16vw4 != null) {
                                c16vw4.LJI(this.f);
                                break;
                            }
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.lo.biz.col.gu.eve5", "ojse", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC1918020zu1 interfaceC1918020zu1LIZ4 = HostServiceUtilsKt.LIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("parse collect fail: ");
                        sb4.append(e4.getMessage());
                        interfaceC1918020zu1LIZ4.log("EventRegister", StringBuilderCache.release(sb4));
                        return;
                    }
                }
                break;
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    public C16VQ(String str, String str2, C16VW c16vw) {
        this.a = str;
        this.b = str2;
        this.c = c16vw;
        C207611165u.LIZIZ(this);
        AnonymousClass0968 anonymousClass0968LJIJI = HostServiceUtilsKt.LJIJI();
        this.g = anonymousClass0968LJIJI;
        if (anonymousClass0968LJIJI != null) {
            anonymousClass0968LJIJI.LIZIZ(this);
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
    }
}

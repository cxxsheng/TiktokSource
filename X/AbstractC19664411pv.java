package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19664411pv<P extends DetailPageViewItemProps> extends AbstractC19659211p5<C19665511q6<P>> {
    public abstract P LJI(JSONObject jSONObject);

    public abstract LayoutWidget<P> LJII(List<? extends PureWidget<DetailPageViewItemProps>> list, C19660911pM c19660911pM, C19664911q0 c19664911q0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19664411pv(C19660911pM componentFactory, String name) {
        super(componentFactory, name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        List<JSONObject> listLIZ;
        Object objCreateFailure;
        C19619511ig c19619511ig;
        C19626811jr c19626811jr;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        if (jSONObject != null) {
            listLIZ = C19643411mX.LIZ(jSONObject);
        } else {
            listLIZ = null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (listLIZ != null) {
            for (JSONObject jSONObject3 : listLIZ) {
                try {
                    C19660911pM c19660911pM = this.LJIIJ;
                    String strLIZIZ = C19643411mX.LIZIZ(jSONObject3);
                    InterfaceC19618611iX interfaceC19618611iX = this.LJI;
                    if (interfaceC19618611iX instanceof C19619511ig) {
                        c19619511ig = (C19619511ig) interfaceC19618611iX;
                    } else {
                        c19619511ig = null;
                    }
                    InterfaceC19618611iX interfaceC19618611iX2 = this.LJII;
                    if (interfaceC19618611iX2 instanceof C19626811jr) {
                        c19626811jr = (C19626811jr) interfaceC19618611iX2;
                    } else {
                        c19626811jr = null;
                    }
                    DetailPageViewItemProps detailPageViewItemPropsLJFF = c19660911pM.LJFF(strLIZIZ, jSONObject3, c19619511ig, c19626811jr, z, i);
                    if (detailPageViewItemPropsLJFF != null) {
                        arrayList.add(detailPageViewItemPropsLJFF);
                        if (Intrinsics.areEqual(C19643411mX.LIZIZ(jSONObject), "col")) {
                            Object c19665011q1 = new C19665011q1();
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("style").optJSONObject("layout");
                                if (jSONObjectOptJSONObject != null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                                } else {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                                }
                                c19665011q1 = C637502Ty.LJII(C19665011q1.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.lay2.abs43", "gpro7", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            C19665011q1 c19665011q12 = (C19665011q1) c19665011q1;
                            if (c19665011q12 != null) {
                                arrayList2.add(c19665011q12);
                            }
                        } else if (Intrinsics.areEqual(C19643411mX.LIZIZ(jSONObject), "col_v5")) {
                            Intrinsics.checkNotNullParameter(jSONObject3, "<this>");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("style");
                            if (jSONObjectOptJSONObject2 == null || (jSONObject2 = jSONObjectOptJSONObject2.optJSONObject("layout")) == null) {
                                jSONObject2 = new JSONObject();
                            }
                            C19665011q1 c19665011q13 = new C19665011q1();
                            c19665011q13.LJIIJJI((float) jSONObject2.optDouble("weight", -1.0d));
                            c19665011q13.LJIIJ(jSONObject2.optInt("margin_top", 0));
                            c19665011q13.LJII(jSONObject2.optInt("margin_bottom", 0));
                            c19665011q13.LJIIIIZZ(jSONObject2.optInt("margin_left", 0));
                            c19665011q13.LJIIIZ(jSONObject2.optInt("margin_right", 0));
                            arrayList2.add(c19665011q13);
                        } else {
                            JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("style").optJSONObject("layout");
                            if (jSONObjectOptJSONObject3 != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            C19665011q1 c19665011q14 = (C19665011q1) C637502Ty.LJII(C19665011q1.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            if (c19665011q14 != null) {
                                arrayList2.add(c19665011q14);
                            }
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam2.com3.lay2.abs43", "gpro7", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C19663711po.LIZ(getClass().getSimpleName(), "getProps", thM1869exceptionOrNullimpl.getMessage());
                    C19655911oY.LIZ(thM1869exceptionOrNullimpl, "layout component-getProps");
                }
            }
        }
        DetailPageViewItemProps detailPageViewItemPropsLJI = LJI(jSONObject);
        if (detailPageViewItemPropsLJI == null) {
            return null;
        }
        return new C19665511q6(detailPageViewItemPropsLJI, arrayList, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r6
      0x0025: PHI (r6v15 X.120v) = (r6v0 X.120v), (r6v16 X.120v) binds: [B:12:0x0023, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029 A[PHI: r6
      0x0029: PHI (r6v14 X.120v) = (r6v0 X.120v), (r6v15 X.120v) binds: [B:12:0x0023, B:14:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[PHI: r6 r7
      0x0030: PHI (r6v1 X.120v) = (r6v14 X.120v), (r6v15 X.120v) binds: [B:16:0x002e, B:14:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r7v0 X.11tJ) = (r7v13 X.11tJ), (r7v14 X.11tJ) binds: [B:16:0x002e, B:14:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[PHI: r6 r7
      0x0034: PHI (r6v13 X.120v) = (r6v1 X.120v), (r6v14 X.120v) binds: [B:18:0x0032, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r7v12 X.11tJ) = (r7v0 X.11tJ), (r7v13 X.11tJ) binds: [B:18:0x0032, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[PHI: r6 r7 r8
      0x003d: PHI (r6v12 X.120v) = (r6v1 X.120v), (r6v13 X.120v) binds: [B:18:0x0032, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r7v11 X.11tJ) = (r7v0 X.11tJ), (r7v12 X.11tJ) binds: [B:18:0x0032, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r8v11 X.11q3) = (r8v0 X.11q3), (r8v12 X.11q3) binds: [B:18:0x0032, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041 A[PHI: r6 r7 r8
      0x0041: PHI (r6v2 X.120v) = (r6v12 X.120v), (r6v13 X.120v) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v1 X.11tJ) = (r7v11 X.11tJ), (r7v12 X.11tJ) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r8v1 X.11q3) = (r8v11 X.11q3), (r8v12 X.11q3) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048 A[PHI: r6 r7 r8 r9
      0x0048: PHI (r6v11 X.120v) = (r6v2 X.120v), (r6v12 X.120v) binds: [B:24:0x0046, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r7v10 X.11tJ) = (r7v1 X.11tJ), (r7v11 X.11tJ) binds: [B:24:0x0046, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r8v10 X.11q3) = (r8v1 X.11q3), (r8v11 X.11q3) binds: [B:24:0x0046, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r9v9 X.11og) = (r9v0 X.11og), (r9v10 X.11og) binds: [B:24:0x0046, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[PHI: r6 r7 r8 r9
      0x004c: PHI (r6v10 X.120v) = (r6v2 X.120v), (r6v11 X.120v) binds: [B:24:0x0046, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r7v9 X.11tJ) = (r7v1 X.11tJ), (r7v10 X.11tJ) binds: [B:24:0x0046, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r8v9 X.11q3) = (r8v1 X.11q3), (r8v10 X.11q3) binds: [B:24:0x0046, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r9v8 X.11og) = (r9v0 X.11og), (r9v9 X.11og) binds: [B:24:0x0046, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[PHI: r6 r7 r8 r9 r10
      0x0054: PHI (r6v3 X.120v) = (r6v10 X.120v), (r6v11 X.120v) binds: [B:28:0x0052, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r7v2 X.11tJ) = (r7v9 X.11tJ), (r7v10 X.11tJ) binds: [B:28:0x0052, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r8v2 X.11q3) = (r8v9 X.11q3), (r8v10 X.11q3) binds: [B:28:0x0052, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r9v1 X.11og) = (r9v8 X.11og), (r9v9 X.11og) binds: [B:28:0x0052, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r10v0 X.0vlb) = (r10v7 X.0vlb), (r10v8 X.0vlb) binds: [B:28:0x0052, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058 A[PHI: r6 r7 r8 r9 r10
      0x0058: PHI (r6v9 X.120v) = (r6v3 X.120v), (r6v10 X.120v) binds: [B:30:0x0056, B:28:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r7v8 X.11tJ) = (r7v2 X.11tJ), (r7v9 X.11tJ) binds: [B:30:0x0056, B:28:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r8v8 X.11q3) = (r8v2 X.11q3), (r8v9 X.11q3) binds: [B:30:0x0056, B:28:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r9v7 X.11og) = (r9v1 X.11og), (r9v8 X.11og) binds: [B:30:0x0056, B:28:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r10v6 X.0vlb) = (r10v0 X.0vlb), (r10v7 X.0vlb) binds: [B:30:0x0056, B:28:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f A[PHI: r6 r7 r8 r9 r10 r11
      0x005f: PHI (r6v8 X.120v) = (r6v3 X.120v), (r6v9 X.120v) binds: [B:30:0x0056, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r7v7 X.11tJ) = (r7v2 X.11tJ), (r7v8 X.11tJ) binds: [B:30:0x0056, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r8v7 X.11q3) = (r8v2 X.11q3), (r8v8 X.11q3) binds: [B:30:0x0056, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r9v6 X.11og) = (r9v1 X.11og), (r9v7 X.11og) binds: [B:30:0x0056, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r10v5 X.0vlb) = (r10v0 X.0vlb), (r10v6 X.0vlb) binds: [B:30:0x0056, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r11v5 X.11tK) = (r11v0 X.11tK), (r11v6 X.11tK) binds: [B:30:0x0056, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063 A[PHI: r6 r7 r8 r9 r10 r11
      0x0063: PHI (r6v4 X.120v) = (r6v8 X.120v), (r6v9 X.120v) binds: [B:34:0x0061, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r7v3 X.11tJ) = (r7v7 X.11tJ), (r7v8 X.11tJ) binds: [B:34:0x0061, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r8v3 X.11q3) = (r8v7 X.11q3), (r8v8 X.11q3) binds: [B:34:0x0061, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r9v2 X.11og) = (r9v6 X.11og), (r9v7 X.11og) binds: [B:34:0x0061, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r10v1 X.0vlb) = (r10v5 X.0vlb), (r10v6 X.0vlb) binds: [B:34:0x0061, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r11v1 X.11tK) = (r11v5 X.11tK), (r11v6 X.11tK) binds: [B:34:0x0061, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a A[PHI: r6 r7 r8 r9 r10 r11 r12
      0x006a: PHI (r6v7 X.120v) = (r6v4 X.120v), (r6v8 X.120v) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r7v6 X.11tJ) = (r7v3 X.11tJ), (r7v7 X.11tJ) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r8v6 X.11q3) = (r8v3 X.11q3), (r8v7 X.11q3) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r9v5 X.11og) = (r9v2 X.11og), (r9v6 X.11og) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r10v4 X.0vlb) = (r10v1 X.0vlb), (r10v5 X.0vlb) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r11v4 X.11tK) = (r11v1 X.11tK), (r11v5 X.11tK) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r12v3 X.11jO) = (r12v0 X.11jO), (r12v4 X.11jO) binds: [B:36:0x0068, B:34:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e A[PHI: r6 r7 r8 r9 r10 r11 r12
      0x006e: PHI (r6v6 X.120v) = (r6v4 X.120v), (r6v7 X.120v) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r7v5 X.11tJ) = (r7v3 X.11tJ), (r7v6 X.11tJ) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r8v5 X.11q3) = (r8v3 X.11q3), (r8v6 X.11q3) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r9v4 X.11og) = (r9v2 X.11og), (r9v5 X.11og) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r10v3 X.0vlb) = (r10v1 X.0vlb), (r10v4 X.0vlb) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r11v3 X.11tK) = (r11v1 X.11tK), (r11v4 X.11tK) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r12v2 X.11jO) = (r12v0 X.11jO), (r12v3 X.11jO) binds: [B:36:0x0068, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.sve_core.PureWidget<X.C19665511q6<P>> LIZ(X.C19664911q0 r18, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r19, androidx.fragment.app.FragmentManager r20, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19665511q6<P>>, kotlin.Unit> r21) {
        /*
            r17 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            X.11q0 r4 = new X.11q0
            r2 = 0
            r3 = r18
            if (r3 == 0) goto L10
            X.11na r5 = r3.LIZ
            if (r5 != 0) goto L17
        L10:
            X.11na r5 = new X.11na
            r0 = 63
            r5.<init>(r2, r0)
        L17:
            r15 = 0
            if (r3 == 0) goto L1e
            X.120v r6 = r3.LIZIZ
            if (r6 != 0) goto L25
        L1e:
            X.120v r6 = new X.120v
            r6.<init>(r15)
            if (r3 == 0) goto L29
        L25:
            X.11tJ r7 = r3.LIZJ
            if (r7 != 0) goto L30
        L29:
            X.11tJ r7 = new X.11tJ
            r7.<init>(r2, r2, r2, r2)
            if (r3 == 0) goto L34
        L30:
            X.11q3 r8 = r3.LIZLLL
            if (r8 != 0) goto L3d
        L34:
            X.11q3 r8 = new X.11q3
            r0 = 31
            r8.<init>(r2, r2, r2, r0)
            if (r3 == 0) goto L41
        L3d:
            X.11og r9 = r3.LJ
            if (r9 != 0) goto L48
        L41:
            X.11og r9 = new X.11og
            r9.<init>(r2)
            if (r3 == 0) goto L4c
        L48:
            X.0vlb r10 = r3.LJFF
            if (r10 != 0) goto L54
        L4c:
            X.0vlb r10 = new X.0vlb
            r0 = 3
            r10.<init>(r2, r0, r2)
            if (r3 == 0) goto L58
        L54:
            X.11tK r11 = r3.LJI
            if (r11 != 0) goto L5f
        L58:
            X.11tK r11 = new X.11tK
            r11.<init>(r2, r2, r2, r2)
            if (r3 == 0) goto L63
        L5f:
            X.11jO r12 = r3.LJII
            if (r12 != 0) goto L6a
        L63:
            X.11jO r12 = new X.11jO
            r12.<init>(r2)
            if (r3 == 0) goto L6e
        L6a:
            X.0b2K r13 = r3.LJIIIIZZ
            if (r13 != 0) goto L73
        L6e:
            X.0b2K r13 = new X.0b2K
            r13.<init>(r15)
        L73:
            X.11kK r14 = new X.11kK
            r2 = r17
            P extends X.0QPa r0 = r2.LJ
            X.11q6 r0 = (X.C19665511q6) r0
            if (r0 == 0) goto Lbb
            java.util.List<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps> r0 = r0.LIZIZ
            if (r0 == 0) goto Lbb
            int r3 = r0.size()
            r0 = 2
            if (r3 < r0) goto Lbb
            com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle r0 = com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle.InRowTwoButton
        L8a:
            r14.<init>(r0)
            r16 = 1024(0x400, float:1.435E-42)
            r3 = r4
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            P extends X.0QPa r0 = r2.LJ
            X.11q6 r0 = (X.C19665511q6) r0
            if (r0 == 0) goto Lbe
            java.util.List<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps> r0 = r0.LIZIZ
            if (r0 == 0) goto Lbe
            java.util.Iterator r5 = r0.iterator()
        La1:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r0 = r5.next()
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r0 = (com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps) r0
            X.11pM r4 = r2.LJIIJ
            int r0 = r0.getType()
            com.bytedance.ies.sve_core.PureWidget r0 = r4.LIZIZ(r0, r3, r15)
            r1.add(r0)
            goto La1
        Lbb:
            com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle r0 = com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle.InRowSingleButton
            goto L8a
        Lbe:
            X.11pM r0 = r2.LJIIJ
            com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget r0 = r2.LJII(r1, r0, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC19664411pv.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}

package X;

import X.C1005530cAG;
import X.C1D42;
import X.C1D4A;
import X.C1D4G;
import X.C1D4H;
import X.C1D4R;
import X.C2254101D4j;
import X.C2254131D4m;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4A, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4A extends C1D4F<C1D4R> {
    public int LIZJ;

    @Override // X.C1D4F
    public final void LIZIZ(C1D4W c1d4w) {
        InterfaceC2253951D3u interfaceC2253951D3uLIZ;
        this.LIZIZ.LJIIJJI(this);
        InterfaceC2253951D3u interfaceC2253951D3uLIZ2 = C1D4F.LIZ();
        if (interfaceC2253951D3uLIZ2 != null && interfaceC2253951D3uLIZ2.AF0() && (interfaceC2253951D3uLIZ = C1D4F.LIZ()) != null) {
            interfaceC2253951D3uLIZ.xM(0, 0, true, "familiar_new_update_number_dot", false, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D4A(C2254101D4j mobHelper, FTDHandlerManager processor) {
        super(mobHelper, processor);
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(processor, "processor");
    }

    @Override // X.C1D4F
    public final void LIZJ(InterfaceC2254111D4k interfaceC2254111D4k, final Function1 handlerCallback) {
        Boolean boolValueOf;
        boolean z;
        InterfaceC2253951D3u interfaceC2253951D3uLIZ;
        final C1D4R data = (C1D4R) interfaceC2254111D4k;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handlerCallback, "handlerCallback");
        int iIntValue = Integer.valueOf(data.LIZIZ).intValue();
        Boolean boolValueOf2 = null;
        if (iIntValue <= 0) {
            C1D4H.LIZLLL(this, "data.showInfo <= 0");
            LIZIZ(null);
            handlerCallback.invoke(FTDShowResult.BASE_DOT_FAIL);
            return;
        }
        String strLIZ = C1D4H.LIZ(data);
        String strLIZIZ = C1D4H.LIZIZ(data);
        if (strLIZ.length() != 0 && strLIZIZ.length() != 0) {
            C2254021D4b c2254021D4b = data.LIZJ;
            if (c2254021D4b != null) {
                boolValueOf = Boolean.valueOf(c2254021D4b.LIZ);
            } else {
                boolValueOf = null;
            }
            if (C0G0D.LIZLLL(boolValueOf) && C1D4H.LIZJ()) {
                C1D4H.LIZLLL(this, "当前在朋友页,无需展示");
                LIZIZ(null);
                handlerCallback.invoke(FTDShowResult.BASE_DOT_FAIL);
                return;
            }
            InterfaceC2253951D3u interfaceC2253951D3uLIZ2 = C1D4F.LIZ();
            if (interfaceC2253951D3uLIZ2 != null && interfaceC2253951D3uLIZ2.AF0() && (interfaceC2253951D3uLIZ = C1D4F.LIZ()) != null && interfaceC2253951D3uLIZ.vB() == iIntValue) {
                this.LIZJ++;
                C1D4H.LIZLLL(this, "当前红点正在展示,无需更新");
                handlerCallback.invoke(FTDShowResult.BASE_DOT_SUCCESS);
                return;
            }
            final int iIntValue2 = Integer.valueOf(data.LIZIZ).intValue();
            final String strLIZ2 = C1D4H.LIZ(data);
            final String strLIZIZ2 = C1D4H.LIZIZ(data);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle show, showCount = ");
            sb.append(iIntValue2);
            C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
            if (data.LIZJ != null && this.LIZIZ.LIZLLL == FTDShowResult.BUBBLE_SUCCESS) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC2253951D3u interfaceC2253951D3uLIZ3 = C1D4F.LIZ();
            if (interfaceC2253951D3uLIZ3 == null) {
                return;
            }
            C2254021D4b c2254021D4b2 = data.LIZJ;
            if (c2254021D4b2 != null) {
                boolValueOf2 = Boolean.valueOf(c2254021D4b2.LIZIZ);
            }
            interfaceC2253951D3uLIZ3.xM(iIntValue2, iIntValue2, C0G0D.LIZLLL(boolValueOf2), strLIZ2, z, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.dot.handler.FTNumHandler$showInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    String str;
                    int i;
                    int i2;
                    int i3;
                    int iIntValue3 = num.intValue();
                    C1D4A c1d4a = this.this$0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handle show real success, change result = ");
                    sb2.append(iIntValue3);
                    C1D4H.LIZLLL(c1d4a, StringBuilderCache.release(sb2));
                    C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
                    Integer numValueOf = Integer.valueOf(iIntValue3);
                    c1005530cAG.getClass();
                    if (C1005530cAG.LIZ(numValueOf)) {
                        Function1<FTDShowResult, Unit> function1 = handlerCallback;
                        if (function1 == null) {
                            this.this$0.LIZIZ.getClass();
                        } else {
                            function1.invoke(FTDShowResult.BASE_DOT_SUCCESS);
                        }
                        C1D4A c1d4a2 = this.this$0;
                        c1d4a2.LIZIZ.LIZ(c1d4a2);
                        C2254101D4j c2254101D4j = this.this$0.LIZ;
                        C1D4G c1d4g = new C1D4G();
                        C1D4A c1d4a3 = this.this$0;
                        int i4 = iIntValue2;
                        String str2 = strLIZIZ2;
                        String str3 = strLIZ2;
                        C1D4R c1d4r = data;
                        c1d4g.LIZ = "show";
                        C1D42 c1d42 = c1d4a3.LIZIZ.LJFF;
                        String str4 = null;
                        if (c1d42 != null) {
                            str = c1d42.LIZIZ;
                        } else {
                            str = null;
                        }
                        c1d4g.LIZIZ = str;
                        c1d4g.LJFF = i4;
                        if (c1d42 != null) {
                            str4 = c1d42.LIZJ;
                        }
                        c1d4g.LJI = str4;
                        c1d4g.LJII = Integer.valueOf(c1d4a3.LIZJ);
                        c1d4g.LJIIIIZZ = str2;
                        c1d4g.LJIIIZ = str3;
                        if (c1d4r == null) {
                            i = 0;
                        } else {
                            i = c1d4r.LIZ.getInt("real_count");
                        }
                        c1d4g.LIZJ = i;
                        if (c1d4r == null) {
                            i2 = 0;
                        } else {
                            i2 = c1d4r.LIZ.getInt("familiar_real_count");
                        }
                        c1d4g.LIZLLL = i2;
                        if (c1d4r == null) {
                            i3 = 0;
                        } else {
                            i3 = c1d4r.LIZ.getInt("familiar_ui_count");
                        }
                        c1d4g.LJ = i3;
                        c2254101D4j.getClass();
                        C2254131D4m.LIZ.getClass();
                        C2254131D4m.LJI(c1d4g);
                        C2254131D4m.LJII(c1d4g);
                        this.this$0.LIZJ = 0;
                    } else {
                        handlerCallback.invoke(FTDShowResult.BASE_DOT_FAIL);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        C1D4H.LIZLLL(this, "componentId OR showDotType is null");
        LIZIZ(null);
        handlerCallback.invoke(FTDShowResult.BASE_DOT_FAIL);
    }
}

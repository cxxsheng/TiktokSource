package X;

import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916950ZrO implements InterfaceC925400a51 {
    public static final /* synthetic */ int LIZJ = 0;
    public InterfaceC916960ZrP LIZ;
    public InterfaceC916960ZrP LIZIZ;

    @Override // X.InterfaceC925400a51
    public final boolean hasDialogShowing() {
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC925400a51
    public final boolean LIZ(InterfaceC916960ZrP dialogWidget) {
        String mergeTag;
        String mergeTag2;
        AbsMergeWidget absMergeWidget;
        AbsMergeWidget absMergeWidget2;
        VHWidget vHWidget;
        AbsMergeWidget absMergeWidget3;
        AbsMergeWidget absMergeWidget4;
        Intrinsics.checkNotNullParameter(dialogWidget, "dialogWidget");
        StringBuilder sb = StringBuilderCache.get();
        boolean z = dialogWidget instanceof VHWidget;
        String mergeTag3 = null;
        if (z && (absMergeWidget4 = (AbsMergeWidget) dialogWidget) != null) {
            mergeTag = absMergeWidget4.getMergeTag();
        } else {
            mergeTag = null;
        }
        sb.append(mergeTag);
        sb.append("  尝试隐藏dialog  ");
        Object obj = this.LIZIZ;
        if ((obj instanceof VHWidget) && (absMergeWidget3 = (AbsMergeWidget) obj) != null) {
            mergeTag2 = absMergeWidget3.getMergeTag();
        } else {
            mergeTag2 = null;
        }
        sb.append(mergeTag2);
        C916970ZrQ.LIZ(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.LIZ, dialogWidget)) {
            this.LIZ = null;
        }
        if (Intrinsics.areEqual(this.LIZIZ, dialogWidget)) {
            this.LIZIZ = null;
            dialogWidget.c0();
            Iterator<T> it = dialogWidget.Y4().LIZIZ.iterator();
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                if ((dialogWidget instanceof VHWidget) && (vHWidget = (VHWidget) dialogWidget) != null) {
                    VHWidget.si(vHWidget, cls, dialogWidget.Y4().LIZLLL, 4);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            if ((dialogWidget instanceof VHWidget) && (absMergeWidget2 = (AbsMergeWidget) dialogWidget) != null) {
                mergeTag3 = absMergeWidget2.getMergeTag();
            }
            sb2.append(mergeTag3);
            sb2.append("  隐藏成功");
            C916970ZrQ.LIZ(StringBuilderCache.release(sb2));
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        if (z && (absMergeWidget = (AbsMergeWidget) dialogWidget) != null) {
            mergeTag3 = absMergeWidget.getMergeTag();
        }
        sb3.append(mergeTag3);
        sb3.append("  当前该弹窗没有在展示");
        C916970ZrQ.LIZ(StringBuilderCache.release(sb3));
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r1.compareTo(r0.Y4().LIZ) >= 0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC925400a51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.InterfaceC916960ZrP r8) {
        /*
            r7 = this;
            java.lang.String r0 = "dialogWidget"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            boolean r2 = r8 instanceof com.bytedance.livesdk.preview.base.VHWidget
            r5 = 0
            if (r2 == 0) goto L60
            r0 = r8
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r0 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r0
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getMergeTag()
        L17:
            r3.append(r0)
            java.lang.String r0 = "  尝试展示dialog  "
            r3.append(r0)
            X.0ZrP r1 = r7.LIZIZ
            boolean r0 = r1 instanceof com.bytedance.livesdk.preview.base.VHWidget
            if (r0 == 0) goto L5e
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r1 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r1
            if (r1 == 0) goto L5e
            java.lang.String r0 = r1.getMergeTag()
        L2d:
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            X.C916970ZrQ.LIZ(r0)
            X.0ZrP r0 = r7.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            r6 = 1
            if (r0 == 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r2 == 0) goto L4e
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r8 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r8
            if (r8 == 0) goto L4e
            java.lang.String r5 = r8.getMergeTag()
        L4e:
            r1.append(r5)
            java.lang.String r0 = "  当前正在展示"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C916970ZrQ.LIZ(r0)
            return r6
        L5e:
            r0 = r5
            goto L2d
        L60:
            r0 = r5
            goto L17
        L62:
            X.0ZrP r0 = r7.LIZIZ
            if (r0 != 0) goto Ld0
            X.0ZrP r0 = r7.LIZ
            if (r0 == 0) goto L81
            X.0Zqm r0 = r8.Y4()
            com.bytedance.livesdk.preview.base.PreviewDialogPriority r1 = r0.LIZ
            X.0ZrP r0 = r7.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0Zqm r0 = r0.Y4()
            com.bytedance.livesdk.preview.base.PreviewDialogPriority r0 = r0.LIZ
            int r0 = r1.compareTo(r0)
            if (r0 < 0) goto Lda
        L81:
            r8.P2()
            X.0Zqm r0 = r8.Y4()
            java.util.List<java.lang.Class<? extends X.0ZrB>> r0 = r0.LIZIZ
            java.util.Iterator r4 = r0.iterator()
        L8e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r3 = r4.next()
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r0 = r8 instanceof com.bytedance.livesdk.preview.base.VHWidget
            if (r0 == 0) goto L8e
            r2 = r8
            com.bytedance.livesdk.preview.base.VHWidget r2 = (com.bytedance.livesdk.preview.base.VHWidget) r2
            if (r2 == 0) goto L8e
            X.0Zqm r0 = r8.Y4()
            X.0aWT r1 = r0.LIZJ
            r0 = 4
            com.bytedance.livesdk.preview.base.VHWidget.Mh(r2, r3, r1, r0)
            goto L8e
        Lae:
            r7.LIZIZ = r8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            boolean r0 = r8 instanceof com.bytedance.livesdk.preview.base.VHWidget
            if (r0 == 0) goto Lc0
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r8 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r8
            if (r8 == 0) goto Lc0
            java.lang.String r5 = r8.getMergeTag()
        Lc0:
            r1.append(r5)
            java.lang.String r0 = "  展示成功"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C916970ZrQ.LIZ(r0)
            return r6
        Ld0:
            X.0ZrP r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto Lda
            r7.LIZ = r5
        Lda:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r2 == 0) goto Le8
            com.bytedance.livesdk.preview.merge.AbsMergeWidget r8 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r8
            if (r8 == 0) goto Le8
            java.lang.String r5 = r8.getMergeTag()
        Le8:
            r1.append(r5)
            java.lang.String r0 = "  展示失败"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C916970ZrQ.LIZ(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C916950ZrO.LIZIZ(X.0ZrP):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC925400a51
    public final boolean LIZJ(InterfaceC916960ZrP dialogWidget, boolean z) {
        String mergeTag;
        String mergeTag2;
        String mergeTag3;
        AbsMergeWidget absMergeWidget;
        AbsMergeWidget absMergeWidget2;
        AbsMergeWidget absMergeWidget3;
        AbsMergeWidget absMergeWidget4;
        String mergeTag4;
        String mergeTag5;
        AbsMergeWidget absMergeWidget5;
        AbsMergeWidget absMergeWidget6;
        AbsMergeWidget absMergeWidget7;
        AbsMergeWidget absMergeWidget8;
        AbsMergeWidget absMergeWidget9;
        AbsMergeWidget absMergeWidget10;
        Intrinsics.checkNotNullParameter(dialogWidget, "dialogWidget");
        String mergeTag6 = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            boolean z2 = dialogWidget instanceof VHWidget;
            if (z2 && (absMergeWidget10 = (AbsMergeWidget) dialogWidget) != null) {
                mergeTag4 = absMergeWidget10.getMergeTag();
            } else {
                mergeTag4 = null;
            }
            sb.append(mergeTag4);
            sb.append("  尝试占位   ");
            Object obj = this.LIZ;
            if ((obj instanceof VHWidget) && (absMergeWidget9 = (AbsMergeWidget) obj) != null) {
                mergeTag5 = absMergeWidget9.getMergeTag();
            } else {
                mergeTag5 = null;
            }
            sb.append(mergeTag5);
            C916970ZrQ.LIZ(StringBuilderCache.release(sb));
            InterfaceC916960ZrP interfaceC916960ZrP = this.LIZ;
            if (interfaceC916960ZrP == null) {
                this.LIZ = dialogWidget;
                StringBuilder sb2 = StringBuilderCache.get();
                if (z2 && (absMergeWidget8 = (AbsMergeWidget) dialogWidget) != null) {
                    mergeTag6 = absMergeWidget8.getMergeTag();
                }
                sb2.append(mergeTag6);
                sb2.append("  当前占位为空");
                C916970ZrQ.LIZ(StringBuilderCache.release(sb2));
                return true;
            }
            if (Intrinsics.areEqual(interfaceC916960ZrP, dialogWidget)) {
                StringBuilder sb3 = StringBuilderCache.get();
                if (z2 && (absMergeWidget7 = (AbsMergeWidget) dialogWidget) != null) {
                    mergeTag6 = absMergeWidget7.getMergeTag();
                }
                sb3.append(mergeTag6);
                sb3.append("  当前占位的就是该dialog");
                C916970ZrQ.LIZ(StringBuilderCache.release(sb3));
                return true;
            }
            InterfaceC916960ZrP interfaceC916960ZrP2 = this.LIZ;
            if (interfaceC916960ZrP2 != null && dialogWidget.Y4().LIZ.compareTo(interfaceC916960ZrP2.Y4().LIZ) >= 0) {
                this.LIZ = dialogWidget;
                StringBuilder sb4 = StringBuilderCache.get();
                if ((dialogWidget instanceof VHWidget) && (absMergeWidget6 = (AbsMergeWidget) dialogWidget) != null) {
                    mergeTag6 = absMergeWidget6.getMergeTag();
                }
                sb4.append(mergeTag6);
                sb4.append("  占位成功");
                C916970ZrQ.LIZ(StringBuilderCache.release(sb4));
                return true;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            if (z2 && (absMergeWidget5 = (AbsMergeWidget) dialogWidget) != null) {
                mergeTag6 = absMergeWidget5.getMergeTag();
            }
            sb5.append(mergeTag6);
            sb5.append("  占位失败");
            C916970ZrQ.LIZ(StringBuilderCache.release(sb5));
            return false;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        boolean z3 = dialogWidget instanceof VHWidget;
        if (z3 && (absMergeWidget4 = (AbsMergeWidget) dialogWidget) != null) {
            mergeTag = absMergeWidget4.getMergeTag();
        } else {
            mergeTag = null;
        }
        sb6.append(mergeTag);
        sb6.append("  尝试取消占位  ");
        Object obj2 = this.LIZ;
        if ((obj2 instanceof VHWidget) && (absMergeWidget3 = (AbsMergeWidget) obj2) != null) {
            mergeTag2 = absMergeWidget3.getMergeTag();
        } else {
            mergeTag2 = null;
        }
        sb6.append(mergeTag2);
        C916970ZrQ.LIZ(StringBuilderCache.release(sb6));
        InterfaceC916960ZrP interfaceC916960ZrP3 = this.LIZ;
        if (interfaceC916960ZrP3 == null) {
            StringBuilder sb7 = StringBuilderCache.get();
            if (z3 && (absMergeWidget2 = (AbsMergeWidget) dialogWidget) != null) {
                mergeTag6 = absMergeWidget2.getMergeTag();
            }
            sb7.append(mergeTag6);
            sb7.append("  当前占位为空");
            C916970ZrQ.LIZ(StringBuilderCache.release(sb7));
        } else {
            if (!Intrinsics.areEqual(interfaceC916960ZrP3, dialogWidget)) {
                return false;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            if (z3 && (absMergeWidget = (AbsMergeWidget) dialogWidget) != null) {
                mergeTag3 = absMergeWidget.getMergeTag();
            } else {
                mergeTag3 = null;
            }
            sb8.append(mergeTag3);
            sb8.append("  取消占位成功");
            C916970ZrQ.LIZ(StringBuilderCache.release(sb8));
            this.LIZ = null;
        }
        return true;
    }
}

package X;

import android.content.Context;
import android.view.View;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Smm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC735730Smm {
    public static final List<AbstractC735730Smm> LJFF = new ArrayList();
    public final View LIZ;
    public final InterfaceC735720Sml LIZIZ;
    public C735760Smp LIZJ;
    public final Context LIZLLL;
    public final TransmitHandler LJ;

    public abstract View LIZ();

    public final void LIZIZ(long j) {
        if (j > 0) {
            LIZJ(false);
        } else {
            LIZJ(true);
        }
    }

    public final void LIZJ(boolean z) {
        QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
        C735760Smp c735760Smp = this.LIZJ;
        if (c735760Smp != null && c735760Smp.isShowing()) {
            if (z) {
                C735760Smp c735760Smp2 = this.LIZJ;
                if (c735760Smp2 != null) {
                    c735760Smp2.LJII();
                }
            } else {
                C735760Smp c735760Smp3 = this.LIZJ;
                if (c735760Smp3 != null) {
                    c735760Smp3.LJI();
                }
            }
            InterfaceC735720Sml interfaceC735720Sml = this.LIZIZ;
            if (interfaceC735720Sml != null) {
                interfaceC735720Sml.LIZJ();
            }
        }
        this.LIZJ = null;
    }

    public AbstractC735730Smm(View contentView, InterfaceC735720Sml interfaceC735720Sml) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
        this.LIZIZ = interfaceC735720Sml;
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZLLL = context;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BaseBubbleView_<init>_handler");
        this.LJ = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x042f A[LOOP:2: B:120:0x0429->B:122:0x042f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d1 A[LOOP:1: B:46:0x01ca->B:48:0x01d1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZLLL(android.graphics.RectF r16, int r17, int r18, float r19, float r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC735730Smm.LIZLLL(android.graphics.RectF, int, int, float, float, boolean):void");
    }
}

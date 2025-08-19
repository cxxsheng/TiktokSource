package X;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607490rpA implements InterfaceC1607360rox {
    public AbstractC1607590rpK LIZ;
    public AbstractC1607460rp7 LIZLLL;
    public final VSInputSectionType LIZIZ = VSInputSectionType.CONTENT;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public final C1607510rpC LJ = new InterfaceC1607660rpR() { // from class: X.0rpC
        @Override // X.InterfaceC1607660rpR
        public final int LJ() {
            AbstractC1607460rp7 abstractC1607460rp7 = this.LIZ.LIZLLL;
            Intrinsics.checkNotNull(abstractC1607460rp7, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VSMsgBoardContentSectionProvider.ContentSectionController");
            return ((C1607500rpB) abstractC1607460rp7).LJIIZILJ;
        }

        @Override // X.InterfaceC1607660rpR
        public final void LIZJ() {
            int length;
            EditText editText;
            EditText editText2;
            Editable text;
            try {
                AbstractC1607590rpK abstractC1607590rpK = this.LIZ.LIZ;
                if (abstractC1607590rpK != null && (editText2 = abstractC1607590rpK.LJFF) != null && (text = editText2.getText()) != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                AbstractC1607590rpK abstractC1607590rpK2 = this.LIZ.LIZ;
                if (abstractC1607590rpK2 != null && (editText = abstractC1607590rpK2.LJFF) != null) {
                    editText.setSelection(length);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.pro4.VSMsgBoardContentSectionProvider$sectionBridge$1", "moveSelectionToLast", "java/lang/Exception", ProfileManager.VERSION);
                LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                StackTraceElement[] stackTrace = e.getStackTrace();
                liveTraceLoggerInst.getClass();
                AbstractC212611182c.LJIILJJIL(stackTrace, 6);
            }
        }

        @Override // X.InterfaceC1607660rpR
        public final void LJFF(final SkinSelection skinSelection) {
            final C1607500rpB c1607500rpB;
            View view;
            AbstractC1607460rp7 abstractC1607460rp7 = this.LIZ.LIZLLL;
            if ((abstractC1607460rp7 instanceof C1607500rpB) && (c1607500rpB = (C1607500rpB) abstractC1607460rp7) != null && (view = c1607500rpB.LIZ) != null) {
                final C1607490rpA c1607490rpA = c1607500rpB.LJIJI;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0rpE
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:112:0x0201  */
                    /* JADX WARN: Removed duplicated region for block: B:151:0x0279  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 976
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1607530rpE.run():void");
                    }
                });
            }
        }
    };

    @Override // X.InterfaceC1607360rox
    public final void LIZ() {
    }

    @Override // X.InterfaceC1607360rox
    public final void LJ() {
    }

    @Override // X.InterfaceC1607360rox
    public final VSInputSectionType LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1607360rox
    public final AbstractC1607460rp7 LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1607360rox
    public final void LIZLLL() {
        AbstractC1607460rp7 abstractC1607460rp7 = this.LIZLLL;
        if (abstractC1607460rp7 != null) {
            abstractC1607460rp7.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01f4  */
    @Override // X.InterfaceC1607360rox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIIIZ(X.AbstractC1607590rpK r13) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607490rpA.LJIIIZ(X.0rpK):android.view.View");
    }

    @Override // X.InterfaceC1607360rox
    public final void LJI(VSInputSectionType vSInputSectionType, View view) {
        C1607450rp6.LIZ(vSInputSectionType, view);
    }
}

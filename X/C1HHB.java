package X;

import Y.AObjectS186S0100000_51;
import android.app.Dialog;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HHB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHB {
    public final StreamAutoAdapterService LIZ;
    public final CompositeDisposable LIZIZ;
    public C1647850ssG LIZJ;
    public final AObjectS186S0100000_51 LIZLLL;

    public C1HHB() {
        StreamAutoAdapterService adapterService = StreamAutoAdapterService.a;
        Intrinsics.checkNotNullParameter(adapterService, "adapterService");
        this.LIZ = adapterService;
        this.LIZIZ = new CompositeDisposable();
        this.LIZLLL = new AObjectS186S0100000_51(this, 0);
    }

    public final void LIZ(final LivePanelEvent livePanelEvent) {
        this.LIZ.getClass();
        if (!StreamAutoAdapterService.o) {
            this.LIZ.getClass();
            StreamAutoAdapterService.LJFF(livePanelEvent);
            return;
        }
        if (Intrinsics.areEqual(livePanelEvent.LIZIZ, "open")) {
            Dialog dialog = livePanelEvent.LIZLLL.get();
            if (dialog != null) {
                if (dialog instanceof LiveStandardSheetDialog) {
                    ((SheetBaseDialog) dialog).setStateCallback(new AnonymousClass1847() { // from class: X.1HHD
                        @Override // X.AnonymousClass1847
                        public final void onStateChanged(View view, int i) {
                            Intrinsics.checkNotNullParameter(view, "view");
                        }

                        @Override // X.AnonymousClass1847
                        public final void LIZ(View view, float f) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("eventType = ");
                            sb.append(livePanelEvent.LIZ);
                            sb.append(", offset = ");
                            sb.append(f);
                            sb.append(", viewHeight = ");
                            sb.append(view.getHeight());
                            ALogger.i("StreamAutoAdapterPanelObserver", StringBuilderCache.release(sb));
                            if (C1408620meP.LIZ.getValue().booleanValue() && livePanelEvent.LIZ == LivePanelType.PERSONAL_PROFILE && f > 0.0f) {
                                return;
                            }
                            this.LIZ.handlePanelScroll(livePanelEvent.LIZ, view.getHeight() * f);
                        }
                    });
                }
                if (dialog instanceof LiveBottomSheetDialog) {
                    ((LiveBottomSheetDialog) dialog).setStateCallback(new AbstractC212649183o() { // from class: X.1HHE
                        @Override // X.AbstractC212649183o
                        public final void LIZIZ(View var1, int i) {
                            Intrinsics.checkNotNullParameter(var1, "var1");
                        }

                        @Override // X.AbstractC212649183o
                        public final void LIZ(View view, float f) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("eventType = ");
                            sb.append(livePanelEvent.LIZ);
                            sb.append(", offset = ");
                            sb.append(f);
                            sb.append(", viewHeight = ");
                            sb.append(view.getHeight());
                            ALogger.i("StreamAutoAdapterPanelObserver", StringBuilderCache.release(sb));
                            if (C1408620meP.LIZ.getValue().booleanValue() && livePanelEvent.LIZ == LivePanelType.PERSONAL_PROFILE && f > 0.0f) {
                                return;
                            }
                            this.LIZ.handlePanelScroll(livePanelEvent.LIZ, view.getHeight() * f);
                        }
                    });
                }
            }
            if (livePanelEvent.LIZJ == 0) {
                Dialog dialog2 = livePanelEvent.LIZLLL.get();
                if (dialog2 == null) {
                    StreamAutoAdapterService streamAutoAdapterService = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("listenCommonPanel failed! ");
                    sb.append(livePanelEvent.LIZ);
                    sb.append(" with null dialog!");
                    streamAutoAdapterService.LJ(StringBuilderCache.release(sb));
                    return;
                }
                final View viewFindViewById = dialog2.findViewById(livePanelEvent.LJ);
                if (viewFindViewById == null) {
                    StreamAutoAdapterService streamAutoAdapterService2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("listenCommonPanel failed! ");
                    sb2.append(livePanelEvent.LIZ);
                    sb2.append(" get root view failed!");
                    streamAutoAdapterService2.LJ(StringBuilderCache.release(sb2));
                    return;
                }
                TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.1HHF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        livePanelEvent.LIZJ = viewFindViewById.getHeight();
                        C1HHB c1hhb = this;
                        c1hhb.LIZ.LIZJ(livePanelEvent);
                    }
                });
                return;
            }
        }
        this.LIZ.LIZJ(livePanelEvent);
    }
}

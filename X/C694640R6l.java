package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694640R6l extends AbstractC753930Tb2 {
    public final FragmentActivity a;
    public final LifecycleOwner b;
    public final ViewModelProvider c;
    public final RecordControlCoreComponent<?> d;
    public final Function0<InterfaceC687550QrG> e;
    public final Function0<InterfaceC694670R6o> f;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Object next;
        int iLJJLIIJ;
        IMediaController mediaController;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C694660R6n) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C694660R6n)) {
            next = null;
        }
        C694660R6n c694660R6n = (C694660R6n) next;
        if (c694660R6n != null && c694660R6n.LIZ) {
            InterfaceC694670R6o interfaceC694670R6oInvoke = this.f.invoke();
            if (interfaceC694670R6oInvoke != null) {
                interfaceC694670R6oInvoke.jN();
            }
            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ("", true);
            return;
        }
        RecordControlCoreComponent<?> recordControlCoreComponent = this.d;
        if (recordControlCoreComponent.P0().UT0()) {
            recordControlCoreComponent.P0().NM0(0);
        }
        recordControlCoreComponent.P0().Kt0(true);
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (next2 instanceof ShortVideoContext) {
                if (next2 != null) {
                    ShortVideoContext shortVideoContext = (ShortVideoContext) next2;
                    Iterator<T> it3 = args.LIZ.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (next3 instanceof Intent) {
                            if (next3 != null) {
                                Intent intent = (Intent) next3;
                                long longExtra = intent.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis());
                                ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = this.e.invoke().l0();
                                if (iCaptureSessionProtoServiceL0 != null && (mediaController = iCaptureSessionProtoServiceL0.getMediaController()) != null) {
                                    iLJJLIIJ = (int) mediaController.LJJLIIJ();
                                } else {
                                    iLJJLIIJ = -1;
                                }
                                C0RXM c0rxm = C0RXM.LIZIZ;
                                C1G59.LIZJ(c0rxm, "");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("tool_performance_start_edit_activity | nodeName: preLinkTotalTimeCost, cpt_dur_ms:");
                                sb.append(System.currentTimeMillis() - longExtra);
                                C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb));
                                int i = shortVideoContext.x2;
                                if (i != 15 && i != 2) {
                                    Keva keva = C0R1T.LIZ;
                                    C0R1T.LIZIZ(0, shortVideoContext.getEditReportModel().getShootWay());
                                    if (!intent.hasExtra("extra_request_code") || intent.getIntExtra("extra_request_code", -1) == -1) {
                                        intent.putExtra("extra_request_code", 12344);
                                    }
                                    C0R9I.LIZIZ("enter infini edit page from: record multi dag");
                                    LIZLLL(longExtra, iLJJLIIJ, intent, shortVideoContext);
                                    this.a.overridePendingTransition(0, 0);
                                } else {
                                    if (!intent.hasExtra("extra_request_code") || intent.getIntExtra("extra_request_code", -1) == -1) {
                                        intent.putExtra("extra_request_code", 12345);
                                    }
                                    C0R9I.LIZIZ("enter infini edit page from: record single dag");
                                    LIZLLL(longExtra, iLJJLIIJ, intent, shortVideoContext);
                                    this.a.overridePendingTransition(0, 0);
                                    Keva keva2 = C0R1T.LIZ;
                                    C0R1T.LIZIZ(1, shortVideoContext.getEditReportModel().getShootWay());
                                }
                                ((C694390R5m) this.c.get(C694390R5m.class)).Zk1("GoEditActivityTask#goEditActivityEnd", false);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("tool_performance_start_edit_activity | nodeName: preLinkTotalTimeCost, cpt_dur_ms:");
                                sb2.append(System.currentTimeMillis() - longExtra);
                                C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb2));
                                this.d.getClass();
                                this.e.invoke().D40();
                                InterfaceC694670R6o interfaceC694670R6oInvoke2 = this.f.invoke();
                                if (interfaceC694670R6oInvoke2 != null) {
                                    interfaceC694670R6oInvoke2.jN();
                                }
                                AVPerformance.a.step("av_video_edit_first_frame", "goEditActivityEnd");
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ("", false);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.content.Intent");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    public final void LIZLLL(final long j, final int i, final Intent intent, final ShortVideoContext shortVideoContext) {
        final LifecycleOwner lifecycleOwnerLJII = C0R66.LJII(this.b, this.a, true);
        if (lifecycleOwnerLJII.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            new InfiniComposerRecordVideoBuilder(j, i).LIZLLL(this.a, intent, shortVideoContext);
        } else {
            lifecycleOwnerLJII.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0R6m
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    lifecycleOwnerLJII.getLifecycle().removeObserver(this);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    new InfiniComposerRecordVideoBuilder(j, i).LIZLLL(this.a, intent, shortVideoContext);
                    lifecycleOwnerLJII.getLifecycle().removeObserver(this);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C694640R6l(FragmentActivity activity, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider, RecordControlCoreComponent<?> recordControlCoreComponent, Function0<? extends InterfaceC687550QrG> cameraApiComponent, Function0<? extends InterfaceC694670R6o> creationXBizRecordApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(creationXBizRecordApi, "creationXBizRecordApi");
        this.a = activity;
        this.b = lifecycleOwner;
        this.c = viewModelProvider;
        this.d = recordControlCoreComponent;
        this.e = cameraApiComponent;
        this.f = creationXBizRecordApi;
    }
}

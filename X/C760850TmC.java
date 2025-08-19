package X;

import X.C503050JhM;
import X.C703150RbK;
import X.C758540TiT;
import X.C758590TiY;
import X.C767150TwM;
import Y.AActionS582S0100000_18;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS50S1200000_12;
import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.BaseInfiniPreviewBmpHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewBmpHelperNew;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760850TmC {
    public static final C760850TmC LIZIZ = new C760850TmC();
    public final /* synthetic */ BaseInfiniPreviewBmpHelper LIZ;

    public C760850TmC() {
        BaseInfiniPreviewBmpHelper infiniPreviewBmpHelperNew;
        if (EditorPerfOptSwitch.LIZ().getEditPreviewBmpHelperOpt()) {
            infiniPreviewBmpHelperNew = new InfiniPreviewBmpHelperNew();
        } else {
            infiniPreviewBmpHelperNew = new BaseInfiniPreviewBmpHelper() { // from class: X.0TmD
                public final C760870TmE LIZJ;

                @Override // com.ss.android.ugc.aweme.tools.infini.core.window.BaseInfiniPreviewBmpHelper
                public final LruCache<Integer, InterfaceC741680SwN> LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [X.0TmE] */
                {
                    final int iIntValue = ((Number) this.LIZ.getValue()).intValue();
                    this.LIZJ = new LruCache<Integer, InterfaceC741680SwN>(iIntValue) { // from class: X.0TmE
                        @Override // android.util.LruCache
                        public final /* bridge */ /* synthetic */ int sizeOf(Integer num, InterfaceC741680SwN interfaceC741680SwN) {
                            return 1;
                        }

                        @Override // android.util.LruCache
                        public final void entryRemoved(boolean z, Integer num, InterfaceC741680SwN interfaceC741680SwN, InterfaceC741680SwN interfaceC741680SwN2) {
                            PackEditorRuntime editor;
                            INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
                            InterfaceC741680SwN interfaceC741680SwN3 = interfaceC741680SwN;
                            super.entryRemoved(z, num, interfaceC741680SwN3, interfaceC741680SwN2);
                            if (z && interfaceC741680SwN3 != null && (editor = interfaceC741680SwN3.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
                                iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL("LRUCache");
                            }
                        }
                    };
                }
            };
        }
        this.LIZ = infiniPreviewBmpHelperNew;
    }

    public final void LIZIZ() {
        BaseInfiniPreviewBmpHelper baseInfiniPreviewBmpHelper = this.LIZ;
        baseInfiniPreviewBmpHelper.getClass();
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewBitmap: clear bitmap, count ");
        sb.append(baseInfiniPreviewBmpHelper.LIZ().size());
        C1G59.LIZJ(infiniFramework, StringBuilderCache.release(sb));
        baseInfiniPreviewBmpHelper.LIZ().evictAll();
    }

    public final Observable<C503050JhM> LIZ(final int i, final Context context, final InterfaceC741680SwN pack, PreviewFrameConfig.TaskFrom from, Pair<Integer, Integer> surfaceSize) {
        String simpleName;
        Object next;
        C758580TiX c758580TiX;
        Map<String, C758240Thz> map;
        C758240Thz c758240Thz;
        Pair<Boolean, String> pairLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        final BaseInfiniPreviewBmpHelper baseInfiniPreviewBmpHelper = this.LIZ;
        baseInfiniPreviewBmpHelper.getClass();
        PreviewFrameConfig previewFrameConfigLIZ = C766840Tvr.LIZ(i, 1.0f, 0, surfaceSize, from, true, 4);
        final INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = pack.getEditor().LJIIJ();
        if (pack.getCreationData() != null && C767150TwM.LIZIZ(pack.getCreationData()) && !iNLEMainTrackEditorRuntimeLJIIJ.LLIFFJFJJ()) {
            Activity activityLIZ = C421590GYg.LIZ(context);
            String second = null;
            if (activityLIZ != null) {
                simpleName = activityLIZ.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            if ("AlsBridgeActivity".equals(simpleName)) {
                if (pack.getCreationData() != null) {
                    Iterator<T> it = C758540TiT.LIZ.LIZJ(pack.getCreationData()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof C758580TiX) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if ((next instanceof C758580TiX) && (c758580TiX = (C758580TiX) next) != null && (map = c758580TiX.LIZ) != null && (c758240Thz = map.get(pack.getData().getUuid())) != null && !c758240Thz.LIZIZ && (pairLIZ = c758240Thz.LIZ.LIZ()) != null) {
                        second = pairLIZ.getSecond();
                    }
                }
                if (StringExtKt.isNotNullOrEmpty(second)) {
                    Observable<C503050JhM> observableSubscribeOn = Observable.create(new AOSubscribeS50S1200000_12(surfaceSize, from, second, 3)).subscribeOn(Schedulers.io());
                    Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                    return observableSubscribeOn;
                }
            }
        }
        if (CreationReviewerExtKt.LLLZ(pack.getCreationData())) {
            NoteMobUtils.LJJIJ(pack.getCreationData(), from.name());
        }
        Observable<C503050JhM> observableDoOnDispose = iNLEMainTrackEditorRuntimeLJIIJ.LLIIII(context, previewFrameConfigLIZ).flatMap(new AFunctionS451S0100000_18(new Function1<C503050JhM, ObservableSource<? extends C503050JhM>>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.BaseInfiniPreviewBmpHelper$getWindowPreviewBitmap$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends C503050JhM> invoke(C503050JhM c503050JhM) {
                String simpleName2;
                String simpleName3;
                C503050JhM bmp = c503050JhM;
                Intrinsics.checkNotNullParameter(bmp, "bmp");
                baseInfiniPreviewBmpHelper.LIZ().put(Integer.valueOf(i), pack);
                iNLEMainTrackEditorRuntimeLJIIJ.LLD();
                if (pack.getCreationData() != null && C767150TwM.LIZIZ(pack.getCreationData())) {
                    Activity activityLIZJ = C703150RbK.LIZJ(context);
                    String simpleName4 = null;
                    if (activityLIZJ != null) {
                        simpleName2 = activityLIZJ.getClass().getSimpleName();
                    } else {
                        simpleName2 = null;
                    }
                    if (!"AlsBridgeActivity".equals(simpleName2)) {
                        Activity activityLIZJ2 = C703150RbK.LIZJ(context);
                        if (activityLIZJ2 != null) {
                            simpleName3 = activityLIZJ2.getClass().getSimpleName();
                        } else {
                            simpleName3 = null;
                        }
                        if (!"CoverChangeActivity".equals(simpleName3)) {
                            Activity activityLIZJ3 = C703150RbK.LIZJ(context);
                            if (activityLIZJ3 != null) {
                                simpleName4 = activityLIZJ3.getClass().getSimpleName();
                            }
                            if (!"CoverEditActivity".equals(simpleName4)) {
                                pack.LJ();
                                CreationData creationData = pack.getCreationData();
                                if (creationData != null) {
                                    C758540TiT.LIZ.onEditPageEvent(creationData, new C758590TiY(bmp.LIZ, pack.getData(), baseInfiniPreviewBmpHelper.LIZIZ));
                                }
                            }
                        }
                    }
                }
                return Observable.just(bmp);
            }
        }, 14)).doOnDispose(new AActionS582S0100000_18(iNLEMainTrackEditorRuntimeLJIIJ, 5));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }
}

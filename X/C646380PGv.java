package X;

import X.C646380PGv;
import X.C646400PGx;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.utils.GsonMap;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GamecpPreviewImagesResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646380PGv extends AbstractC667450Pzw<C646390PGw, GamecpPreviewImagesResultModel> {
    public static Map LJIIIIZZ(JsonObject jsonObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jsonObject != null) {
            Lazy lazy = UtilsKt.LIZ;
            for (Map.Entry<String, Object> entry : new GsonMap(jsonObject).entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean z;
        boolean zBooleanValue;
        int iIntValue;
        String strLIZJ;
        C646390PGw params = (C646390PGw) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listLIZIZ = params.LIZIZ();
        final boolean z2 = false;
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1EWE.LIZIZ(4, "GamecpPreviewImagesMethod", "fail to preview images,imageList is empty");
            GamecpPreviewImagesResultModel gamecpPreviewImagesResultModel = new GamecpPreviewImagesResultModel();
            gamecpPreviewImagesResultModel.LIZ(GamecpPreviewImagesResultModel.Code.Failed);
            gamecpPreviewImagesResultModel.LIZIZ("fail to preview images,imageList is empty");
            finishWithResult(gamecpPreviewImagesResultModel);
            return;
        }
        try {
            Boolean boolLIZ = params.LIZ();
            if (boolLIZ != null) {
                zBooleanValue = boolLIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Integer numLIZJ = params.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            final C646400PGx c646400PGxLJ = params.LJ();
            if (c646400PGxLJ != null && (strLIZJ = c646400PGxLJ.LIZJ()) != null && strLIZJ.length() > 0) {
                z2 = true;
            }
            if (zBooleanValue) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(new PVMediaModel((String) it.next(), 1));
                }
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C830940Wbx.LIZ(context2, arrayList, iIntValue, null, null, new PhotoViewerListener() { // from class: com.bytedance.android.gamecp.hybrid_impl.jsb.GamecpPreviewImagesMethod$invoke$3
                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onDestroy(int i) {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onPageSelected(int i) {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onPrepared() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onRenderStart() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onUserChangeProgress() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onVideoCompleted() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onVideoMuteStateChange(boolean z3) {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onVideoPause() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onVideoPlay() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onVideoRePlay() {
                    }

                    @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                    public void onShow(Activity activity, View view) {
                        if (z2 && activity != null && view != null && c646400PGxLJ != null) {
                            C646380PGv c646380PGv = this;
                            C646400PGx c646400PGx = c646400PGxLJ;
                            Intrinsics.checkNotNull(c646400PGx);
                            c646380PGv.getClass();
                            C646380PGv.LJIIIZ(activity, view, c646400PGx);
                        }
                    }
                }, 24);
            } else {
                IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                if (iGameCPService != null) {
                    Context context3 = context.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    listLIZIZ.size();
                    iGameCPService.v(context3, iIntValue, listLIZIZ, params.LIZLLL(), new Function3<String, Object, View, Unit>() { // from class: com.bytedance.android.gamecp.hybrid_impl.jsb.GamecpPreviewImagesMethod$invoke$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj2, View view) {
                            String type = str;
                            View view2 = view;
                            Intrinsics.checkNotNullParameter(type, "type");
                            if (z2 && obj2 != null && view2 != null && c646400PGxLJ != null) {
                                C646380PGv c646380PGv = this;
                                C646400PGx c646400PGx = c646400PGxLJ;
                                c646380PGv.getClass();
                                if (Intrinsics.areEqual(type, "show")) {
                                    C646380PGv.LJIIIZ(obj2, view2, c646400PGx);
                                    GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                                    GamecpTracker.LJIILL(obj2);
                                } else if (Intrinsics.areEqual(type, "dismiss")) {
                                    GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
                                    GamecpTracker.LJIILJJIL(obj2);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            GamecpPreviewImagesResultModel gamecpPreviewImagesResultModel2 = new GamecpPreviewImagesResultModel();
            gamecpPreviewImagesResultModel2.LIZ(GamecpPreviewImagesResultModel.Code.Success);
            finishWithResult(gamecpPreviewImagesResultModel2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.gam79", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail to preview images, error: ");
            sb.append(th.getMessage());
            C1EWE.LIZIZ(4, "GamecpPreviewImagesMethod", StringBuilderCache.release(sb));
            GamecpPreviewImagesResultModel gamecpPreviewImagesResultModel3 = new GamecpPreviewImagesResultModel();
            gamecpPreviewImagesResultModel3.LIZ(GamecpPreviewImagesResultModel.Code.Failed);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fail to preview images, error: ");
            sb2.append(th.getMessage());
            gamecpPreviewImagesResultModel3.LIZIZ(StringBuilderCache.release(sb2));
            finishWithResult(gamecpPreviewImagesResultModel3);
        }
    }

    public static void LJIIIZ(Object obj, View view, C646400PGx c646400PGx) {
        final int iIntValue;
        try {
            String strLIZJ = c646400PGx.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            Map mapLJIIIIZZ = LJIIIIZZ(c646400PGx.LIZIZ());
            Integer numLIZ = c646400PGx.LIZ();
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 3;
            }
            Map mapLJIIIIZZ2 = LJIIIIZZ(c646400PGx.LIZLLL());
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIJI(obj, view, strLIZJ, mapLJIIIIZZ, mapLJIIIIZZ2, new TrackRegisterStrategy() { // from class: X.0PGy
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return iIntValue;
                }
            }, true);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.gam79", "regpag", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}

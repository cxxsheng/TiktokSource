package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.impl.ReplayProgressService;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.071x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18386071x implements AnonymousClass0710, C07VH {
    public final VSApplicationScope a;
    public final Map<Integer, IReplayInnerProgressService> b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AnonymousClass0710
    public final void LIZIZ() {
        AnonymousClass0769 anonymousClass0769 = AnonymousClass0769.LIZ;
    }

    @Override // X.AnonymousClass0710
    public final void LIZJ() {
    }

    @Override // X.AnonymousClass0710
    public final void LJIIIIZZ() {
    }

    @Override // X.AnonymousClass0710
    public final AnonymousClass0714 LIZLLL() {
        return new AnonymousClass0714();
    }

    public C18386071x(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new LinkedHashMap();
    }

    @Override // X.AnonymousClass0710
    public final void releaseService(DataCenter dataCenter) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start do PlayerBrickService release for dataCenter:");
        int iHashCode2 = 0;
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.w("ReplayPlayerServiceImpl", StringBuilderCache.release(sb));
        if (dataCenter != null) {
            iHashCode2 = dataCenter.hashCode();
        }
        this.b.remove(Integer.valueOf(iHashCode2));
    }

    @Override // X.AnonymousClass0710
    public final IReplayInnerProgressService LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        IReplayInnerProgressService iReplayInnerProgressService = (IReplayInnerProgressService) ((LinkedHashMap) this.b).get(Integer.valueOf(dataCenter.hashCode()));
        if (iReplayInnerProgressService == null) {
            ReplayProgressService replayProgressService = new ReplayProgressService();
            this.b.put(Integer.valueOf(dataCenter.hashCode()), replayProgressService);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create IReplayProgressService for dataCenter:");
            sb.append(dataCenter.hashCode());
            sb.append(",now size:");
            sb.append(this.b.size());
            ALogger.w("ReplayPlayerServiceImpl", StringBuilderCache.release(sb));
            return replayProgressService;
        }
        return iReplayInnerProgressService;
    }

    @Override // X.AnonymousClass0710
    public final C1716806h9 LJII(Context context, ReplayDataContext replayDataContext, C1718006hL c1718006hL) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1716806h9(context, c1718006hL);
    }

    @Override // X.AnonymousClass0710
    public final void LJIIIZ(long j, Bundle bundle, C18380071r preloadStrategy) {
        VideoModel videoModelLJ;
        long j2;
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        if (bundle != null) {
            String string = bundle.getString("live.intent.extra.VIDEO_MODEL");
            if (!TextUtils.isEmpty(string) && (videoModelLJ = AnonymousClass0732.LJ(string)) != null) {
                ReplayVideoPositionInfo.Companion.getClass();
                AnonymousClass0724 anonymousClass0724LIZ = C072L.LIZ(videoModelLJ, j, C072K.LIZ(bundle));
                int i = anonymousClass0724LIZ.LIZIZ;
                if (i != 0) {
                    if (i != 1 && i != 4) {
                        j2 = anonymousClass0724LIZ.LIZ;
                        if (j2 <= 0) {
                            j2 = 0;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload episode with highLight, start pos = ");
                        sb.append(j2);
                        sb.append(", id = ");
                        sb.append(j);
                        ALogger.d("VideoPreloadHelper", StringBuilderCache.release(sb));
                    } else {
                        long j3 = anonymousClass0724LIZ.LIZ;
                        if (0 <= j3 && j3 < 2001) {
                            j2 = 0;
                        } else {
                            j2 = -1;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preload cancel due to episode with history, id = ");
                        sb2.append(j);
                        ALogger.d("VideoPreloadHelper", StringBuilderCache.release(sb2));
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preload episode with default, start pos = $0, id = ");
                    sb3.append(j);
                    ALogger.i("VideoPreloadHelper", StringBuilderCache.release(sb3));
                    j2 = 0;
                }
                Resolution resolutionLIZ = AnonymousClass0732.LIZ(videoModelLJ);
                if (j2 >= 0) {
                    String videoRefStr = videoModelLJ.getVideoRefStr(2);
                    preloadStrategy.LIZ(resolutionLIZ);
                    final C072E c072e = new C072E(videoRefStr, videoModelLJ, 819200L, j2, resolutionLIZ, 1, Long.valueOf(j), bundle);
                    String str = c072e.LIZ;
                    if (str != null && str.length() > 0 && c072e.LIZJ > 0) {
                        ConcurrentHashMap<String, C072E> concurrentHashMap = C072B.LIZ;
                        if (!concurrentHashMap.contains(c072e.LIZ)) {
                            String str2 = c072e.LIZ;
                            if (str2 != null) {
                                concurrentHashMap.put(str2, c072e);
                            }
                            PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(c072e.LIZIZ, c072e.LJ, c072e.LIZJ, c072e.LIZLLL, false);
                            preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0721
                                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                                    Integer numValueOf;
                                    if (preLoaderItemCallBackInfo != null && (numValueOf = Integer.valueOf(preLoaderItemCallBackInfo.getKey())) != null) {
                                        if (numValueOf.intValue() == 2) {
                                            TypeIntrinsics.asMutableMap(C072B.LIZ).remove(c072e.LIZ);
                                        } else if (numValueOf.intValue() == 3) {
                                            TypeIntrinsics.asMutableMap(C072B.LIZ).remove(c072e.LIZ);
                                        } else {
                                            if (numValueOf.intValue() != 5) {
                                                return;
                                            }
                                            TypeIntrinsics.asMutableMap(C072B.LIZ).remove(c072e.LIZ);
                                        }
                                    }
                                }
                            });
                            TTVideoEngine.addTask(preloaderVideoModelItem);
                        }
                    }
                }
            }
        }
    }

    @Override // X.AnonymousClass0710
    public final C072F LJFF(C18363071a listener, long j, String str, C071J c071j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C072F(listener, j, str, c071j, dataCenter);
    }
}

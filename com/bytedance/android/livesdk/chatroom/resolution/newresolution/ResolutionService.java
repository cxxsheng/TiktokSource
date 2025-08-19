package com.bytedance.android.livesdk.chatroom.resolution.newresolution;

import X.C0ZUV;
import X.C0ZXC;
import X.C0ZXE;
import X.C0ZXH;
import X.C0ZXJ;
import X.C0ZXK;
import X.C0ZXL;
import X.C1948407dP;
import X.C1948507dQ;
import X.C283020AwL;
import X.C632560Okl;
import X.InterfaceC1162704Zy;
import X.InterfaceC912590ZkM;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor;
import com.bytedance.android.livesdk.chatroom.resolution.tips.rec.PlayerRecResolutionTips;
import com.bytedance.android.livesdk.chatroom.resolution.tips.stall.PlayerStallResolutionTips;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ResolutionService implements IResolutionService {
    public final Lazy playerResolutionTipsHelper$delegate;
    public final LiveUnifyBoxConfig unifyBoxConfig;

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public void clearAutoModeFlag() {
        AudienceVideoResolutionManager.LIZ.getClass();
    }

    private final C0ZXK getPlayerResolutionTipsHelper() {
        return (C0ZXK) this.playerResolutionTipsHelper$delegate.getValue();
    }

    public ResolutionService() {
        if (!ServiceManager.LJFF(IResolutionService.class)) {
            ServiceManager.registerService(IResolutionService.class, this);
        }
        this.unifyBoxConfig = LiveSettingKeys.LIVE_UNIFY_BOX_CONFIG.getValue();
        this.playerResolutionTipsHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(444));
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public void initRoomResolutionSetting(DataCenter dataCenter) {
        AudienceVideoResolutionManager.LJIIJJI(dataCenter);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public String getMultiStreamDefaultQualitySdkKey(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        return C283020AwL.LIZ(room);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public C0ZUV getPreviewResolution(IRoom iRoom) {
        String multiStreamDefaultQualitySdkKey;
        IBaseStreamUrl streamUrl;
        LiveUnifyBoxConfig liveUnifyBoxConfig = this.unifyBoxConfig;
        if (liveUnifyBoxConfig != null && liveUnifyBoxConfig.getResolutionMove() && LiveUnifyBoxConfig.Companion.getUnifyServiceInit()) {
            if (iRoom == null || (streamUrl = iRoom.getStreamUrl()) == null || (multiStreamDefaultQualitySdkKey = streamUrl.getMultiStreamDefaultQualitySdkKey()) == null || multiStreamDefaultQualitySdkKey.length() == 0) {
                multiStreamDefaultQualitySdkKey = "origin";
            }
            return new C0ZUV(multiStreamDefaultQualitySdkKey, GeckoXAdapter.INVALID_BUCKET_ID, null, 12);
        }
        return getPreviewResolutionNew(iRoom);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public void onRoomExit(long j) {
        C0ZXK playerResolutionTipsHelper = getPlayerResolutionTipsHelper();
        Iterator it = ((ArrayList) playerResolutionTipsHelper.LIZ).iterator();
        while (it.hasNext()) {
            ((C0ZXJ) it.next()).onRoomExit(j);
        }
        ((ArrayList) playerResolutionTipsHelper.LIZ).clear();
        InterfaceC1162704Zy interfaceC1162704ZyLIZIZ = C1948407dP.LIZIZ();
        if (interfaceC1162704ZyLIZIZ != null) {
            interfaceC1162704ZyLIZIZ.setValue(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0136  */
    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C0ZUV getPreviewResolutionNew(com.bytedance.android.livesdkapi.depend.model.live.IRoom r19) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.newresolution.ResolutionService.getPreviewResolutionNew(com.bytedance.android.livesdkapi.depend.model.live.IRoom):X.0ZUV");
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public void reportResolutionChangeEvent(String changeType, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        AudienceVideoResolutionManager.LIZ.getClass();
        AudienceVideoResolutionManager.LJIJJLI(changeType, iRoom);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public C0ZUV getWindowDefaultResolutionSdkKeyNew(IRoom room, String windowScene) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(windowScene, "windowScene");
        List<C0ZXH> list = C0ZXE.LIZ;
        return C0ZXE.LIZ((Room) room, windowScene);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public C0ZUV getWindowDefaultResolutionSdkKey(IRoom room, String windowScene) {
        String multiStreamDefaultQualitySdkKey;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(windowScene, "windowScene");
        LiveUnifyBoxConfig liveUnifyBoxConfig = this.unifyBoxConfig;
        if (liveUnifyBoxConfig != null && liveUnifyBoxConfig.getResolutionMove() && LiveUnifyBoxConfig.Companion.getUnifyServiceInit()) {
            if (!Intrinsics.areEqual(windowScene, "small_window_resolution")) {
                List<C0ZXH> list = C0ZXE.LIZ;
                return C0ZXE.LIZ((Room) room, windowScene);
            }
            IBaseStreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl == null || (multiStreamDefaultQualitySdkKey = streamUrl.getMultiStreamDefaultQualitySdkKey()) == null || multiStreamDefaultQualitySdkKey.length() == 0) {
                multiStreamDefaultQualitySdkKey = "origin";
            }
            return new C0ZUV(multiStreamDefaultQualitySdkKey, GeckoXAdapter.INVALID_BUCKET_ID, null, 12);
        }
        List<C0ZXH> list2 = C0ZXE.LIZ;
        return C0ZXE.LIZ((Room) room, windowScene);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public C0ZUV getPullStreamResolution(long j, IBaseStreamUrl iBaseStreamUrl, boolean z) {
        String multiStreamDefaultQualitySdkKey;
        LiveUnifyBoxConfig liveUnifyBoxConfig = this.unifyBoxConfig;
        if (liveUnifyBoxConfig != null && liveUnifyBoxConfig.getResolutionMove() && LiveUnifyBoxConfig.Companion.getUnifyServiceInit()) {
            if (iBaseStreamUrl == null || (multiStreamDefaultQualitySdkKey = iBaseStreamUrl.getMultiStreamDefaultQualitySdkKey()) == null || multiStreamDefaultQualitySdkKey.length() == 0) {
                multiStreamDefaultQualitySdkKey = "origin";
            }
            return new C0ZUV(multiStreamDefaultQualitySdkKey, GeckoXAdapter.INVALID_BUCKET_ID, null, 12);
        }
        return getPullStreamResolutionNew(j, iBaseStreamUrl, z);
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public C0ZUV getPullStreamResolutionNew(long j, IBaseStreamUrl iBaseStreamUrl, boolean z) {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("is_in_inner_live_new", Boolean.TRUE, FeatureType.MONITOR);
        }
        List<C0ZXH> list = C0ZXE.LIZ;
        if (iBaseStreamUrl == null) {
            AutoResolutionManager autoResolutionManager = InnerResolutionProcessor.LJI;
            Long lValueOf = Long.valueOf(j);
            autoResolutionManager.getClass();
            AutoResolutionManager.LJII(0, lValueOf);
            return null;
        }
        C0ZXH.LIZ.getClass();
        C0ZXL.LIZIZ = z;
        Iterator it = ((ArrayList) C0ZXE.LIZ).iterator();
        while (true) {
            String str = "origin";
            if (it.hasNext()) {
                C0ZXH c0zxh = (C0ZXH) it.next();
                String strLIZ = C0ZXC.LIZ(iBaseStreamUrl);
                if (strLIZ != null) {
                    str = strLIZ;
                }
                C0ZUV c0zuvLIZ = c0zxh.LIZ(j, iBaseStreamUrl, str, "pull_stream_resolution");
                if (C632560Okl.LIZ.getValue().booleanValue()) {
                    if (c0zuvLIZ != null && c0zxh.LIZIZ(iBaseStreamUrl, c0zuvLIZ.LIZ) != 0) {
                        AutoResolutionManager autoResolutionManager2 = InnerResolutionProcessor.LJI;
                        Long lValueOf2 = Long.valueOf(j);
                        autoResolutionManager2.getClass();
                        AutoResolutionManager.LJIIL(lValueOf2, c0zuvLIZ);
                        return c0zuvLIZ;
                    }
                } else if (c0zuvLIZ != null) {
                    AutoResolutionManager autoResolutionManager3 = InnerResolutionProcessor.LJI;
                    Long lValueOf3 = Long.valueOf(j);
                    autoResolutionManager3.getClass();
                    AutoResolutionManager.LJIIL(lValueOf3, c0zuvLIZ);
                    return c0zuvLIZ;
                }
            } else {
                String strLIZ2 = C0ZXC.LIZ(iBaseStreamUrl);
                if (strLIZ2 != null) {
                    str = strLIZ2;
                }
                C0ZUV c0zuv = new C0ZUV(str, GeckoXAdapter.INVALID_BUCKET_ID, null, 12);
                AutoResolutionManager autoResolutionManager4 = InnerResolutionProcessor.LJI;
                Long lValueOf4 = Long.valueOf(j);
                autoResolutionManager4.getClass();
                AutoResolutionManager.LJIIL(lValueOf4, c0zuv);
                return c0zuv;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.resolution.IResolutionService
    public void onRoomEnter(Context context, LifecycleOwner lifecycleOwner, long j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZXK playerResolutionTipsHelper = getPlayerResolutionTipsHelper();
        playerResolutionTipsHelper.getClass();
        C1948407dP.LIZ = (C1948507dQ) StrategyConvertHelper.getObjectStrategyValue("live_player_resolution_switch_tips", new C1948507dQ(60000L, 10, 2), true, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTipsHelper parse config:");
        sb.append(C1948407dP.LIZ);
        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb));
        ((ArrayList) playerResolutionTipsHelper.LIZ).add(new PlayerStallResolutionTips());
        ((ArrayList) playerResolutionTipsHelper.LIZ).add(new PlayerRecResolutionTips());
        Iterator it = ((ArrayList) playerResolutionTipsHelper.LIZ).iterator();
        while (it.hasNext()) {
            ((C0ZXJ) it.next()).onRoomEnter(context, lifecycleOwner, j, dataCenter);
        }
    }
}

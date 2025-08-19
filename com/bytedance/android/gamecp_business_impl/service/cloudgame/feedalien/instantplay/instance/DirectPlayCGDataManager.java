package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance;

import X.C1680720tjH;
import X.C646030PFm;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DirectPlayCGDataManager {
    public final C1680720tjH LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public Pair<Integer, Integer> LJ;
    public final Lazy LJFF;

    public DirectPlayCGDataManager(C1680720tjH feedPlayContext) {
        Intrinsics.checkNotNullParameter(feedPlayContext, "feedPlayContext");
        this.LIZ = feedPlayContext;
        new Pair(0, 0);
        this.LJ = new Pair<>(0, 0);
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 1));
    }

    public final String LIZ(String str, boolean z) {
        String schema;
        String strAppendOrReplaceData;
        String strAppendOrReplaceData2;
        String strAppendOrReplaceData3;
        String str2;
        String aid;
        String aid2;
        GameInfo gameInfo = this.LIZ.LIZJ.getGameInfo();
        String str3 = "";
        if (gameInfo == null || (schema = gameInfo.getSchema()) == null) {
            schema = "";
        }
        if (schema.length() == 0) {
            return schema;
        }
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        String strAppendOrReplaceData4 = null;
        if (iGameCpCloudGameService != null) {
            if (str == null) {
                str = "";
            }
            strAppendOrReplaceData = iGameCpCloudGameService.appendOrReplaceData(schema, "enter_from", str);
        } else {
            strAppendOrReplaceData = null;
        }
        IGameCpCloudGameService iGameCpCloudGameService2 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService2 != null) {
            Aweme aweme = this.LIZ.LIZIZ;
            if (aweme == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            strAppendOrReplaceData2 = iGameCpCloudGameService2.appendOrReplaceData(strAppendOrReplaceData, "aweme_id", aid2);
        } else {
            strAppendOrReplaceData2 = null;
        }
        IGameCpCloudGameService iGameCpCloudGameService3 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService3 != null) {
            Aweme aweme2 = this.LIZ.LIZIZ;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str3 = aid;
            }
            strAppendOrReplaceData3 = iGameCpCloudGameService3.appendOrReplaceData(strAppendOrReplaceData2, "video_id", str3);
        } else {
            strAppendOrReplaceData3 = null;
        }
        IGameCpCloudGameService iGameCpCloudGameService4 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService4 != null) {
            strAppendOrReplaceData4 = iGameCpCloudGameService4.appendOrReplaceData(strAppendOrReplaceData3, Scene.SCENE_SERVICE, 2);
        }
        IGameCpCloudGameService iGameCpCloudGameService5 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService5 != null) {
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            String strAppendOrReplaceData5 = iGameCpCloudGameService5.appendOrReplaceData(strAppendOrReplaceData4, "need_launch_container", str2);
            if (strAppendOrReplaceData5 != null) {
                return strAppendOrReplaceData5;
            }
        }
        return schema;
    }
}

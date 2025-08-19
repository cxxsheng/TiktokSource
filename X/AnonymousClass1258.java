package X;

import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.gamecp.cloudgame_impl.desktop.DesktopHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameAnnouncementHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameHybridHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameNetworkListenerHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameSidebarHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameSubscriptionHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController;
import com.bytedance.gamecp.cloudgame_impl.helper.CommercializeHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CustomGameMessageHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.helper.GameDurationHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.GamePackageScriptHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.ResolutionStrategyHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.VideoOrOfficialPerformanceMonitor;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.BasePerformDataHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.CellularEnhancementHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.DynamicConfigHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.LiveMonitorHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseExposureHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@Deprecated(message = "请使用新的ICloudGameRuntimeProvider，后续会废弃")
/* renamed from: X.1258, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1258 {
    public InterfaceC197421125w LIZ;
    public final List<AbstractC197420125v> LIZIZ;
    public final CloudGameFloatViewHelper LIZJ;
    public final C197406125h LIZLLL;
    public final CloudGameDialogHelper LJ;
    public final CloudGamePlayEventHelper LJFF;
    public final CommercializeHelper LJI;
    public CloudGamePayHelper LJII;
    public final C126I LJIIIIZZ;
    public final BasePerformDataHelper LJIIIZ;
    public final DesktopHelper LJIIJ;
    public final GameDurationHelper LJIIJJI;
    public final GamePackageScriptHelper LJIIL;
    public final CustomGameMessageHelper LJIILIIL;
    public final CloudGameHybridHelper LJIILJJIL;
    public final C123W LJIILL;
    public final CGMapJumpEditorTool LJIILLIIL;
    public final DynamicConfigHelper LJIIZILJ;
    public final ResolutionStrategyHelper LJIJ;
    public final CloudGameFeedbackHelper LJIJI;
    public final FeatureHelper LJIJJ;
    public final CloudGameToastController LJIJJLI;
    public final CloudGameAnnouncementHelper LJIL;
    public final CGTXLoginBusiness LJJ;
    public final CloudGameSidebarHelper LJJI;
    public final CloudGameSubscriptionHelper LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public GameOrientation LJJIIZ;
    public long LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public CloudGameContext.CloudScene LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public JSONObject LJJIJLIJ;
    public Integer LJJIL;
    public boolean LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public CloudGameStartParam LJJJJ;
    public boolean LJJJJI;

    public final DownloadProvider LIZ() {
        C19758012Bz c19758012BzLJJJJLI;
        InterfaceC197421125w interfaceC197421125w = this.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null) {
            return (DownloadProvider) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(DownloadProvider.class));
        }
        return null;
    }

    public final void onPerformanceEvent(C197415125q c197415125q) {
        Iterator<AbstractC197420125v> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onPerformanceEvent(c197415125q);
        }
    }

    public AnonymousClass1258(InterfaceC197421125w interfaceC197421125w) {
        this.LIZ = interfaceC197421125w;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        CloudGameFloatViewHelper cloudGameFloatViewHelper = new CloudGameFloatViewHelper(this);
        arrayList.add(cloudGameFloatViewHelper);
        this.LIZJ = cloudGameFloatViewHelper;
        C197406125h c197406125h = new C197406125h(this);
        arrayList.add(c197406125h);
        this.LIZLLL = c197406125h;
        CloudGameDialogHelper cloudGameDialogHelper = new CloudGameDialogHelper(this);
        arrayList.add(cloudGameDialogHelper);
        this.LJ = cloudGameDialogHelper;
        CloudGamePlayEventHelper cloudGamePlayEventHelper = new CloudGamePlayEventHelper(this);
        arrayList.add(cloudGamePlayEventHelper);
        this.LJFF = cloudGamePlayEventHelper;
        CommercializeHelper commercializeHelper = new CommercializeHelper(this);
        arrayList.add(commercializeHelper);
        this.LJI = commercializeHelper;
        C126I c126i = new C126I(this);
        arrayList.add(c126i);
        this.LJIIIIZZ = c126i;
        arrayList.add(new VideoOrOfficialPerformanceMonitor(this));
        BasePerformDataHelper basePerformDataHelper = new BasePerformDataHelper(this);
        arrayList.add(basePerformDataHelper);
        this.LJIIIZ = basePerformDataHelper;
        arrayList.add(new LiveMonitorHelper(this));
        DesktopHelper desktopHelper = new DesktopHelper(this);
        arrayList.add(desktopHelper);
        this.LJIIJ = desktopHelper;
        GameDurationHelper gameDurationHelper = new GameDurationHelper(this);
        arrayList.add(gameDurationHelper);
        this.LJIIJJI = gameDurationHelper;
        GamePackageScriptHelper gamePackageScriptHelper = new GamePackageScriptHelper(this);
        arrayList.add(gamePackageScriptHelper);
        this.LJIIL = gamePackageScriptHelper;
        this.LJIILIIL = new CustomGameMessageHelper(this);
        CloudGameHybridHelper cloudGameHybridHelper = new CloudGameHybridHelper(this);
        arrayList.add(cloudGameHybridHelper);
        this.LJIILJJIL = cloudGameHybridHelper;
        C123W c123w = new C123W(this);
        arrayList.add(c123w);
        this.LJIILL = c123w;
        CGMapJumpEditorTool cGMapJumpEditorTool = new CGMapJumpEditorTool(this);
        arrayList.add(cGMapJumpEditorTool);
        this.LJIILLIIL = cGMapJumpEditorTool;
        arrayList.add(new CloudGameNetworkListenerHelper(this));
        DynamicConfigHelper dynamicConfigHelper = new DynamicConfigHelper(this);
        arrayList.add(dynamicConfigHelper);
        this.LJIIZILJ = dynamicConfigHelper;
        ResolutionStrategyHelper resolutionStrategyHelper = new ResolutionStrategyHelper(this);
        arrayList.add(resolutionStrategyHelper);
        this.LJIJ = resolutionStrategyHelper;
        arrayList.add(new CellularEnhancementHelper(this));
        CloudGameFeedbackHelper cloudGameFeedbackHelper = new CloudGameFeedbackHelper(this, resolutionStrategyHelper);
        arrayList.add(cloudGameFeedbackHelper);
        this.LJIJI = cloudGameFeedbackHelper;
        arrayList.add(new C197310121p(this));
        arrayList.add(new PreciseExposureHelper(this));
        FeatureHelper featureHelper = new FeatureHelper(this);
        arrayList.add(featureHelper);
        this.LJIJJ = featureHelper;
        CloudGameToastController cloudGameToastController = new CloudGameToastController(this);
        arrayList.add(cloudGameToastController);
        this.LJIJJLI = cloudGameToastController;
        CloudGameAnnouncementHelper cloudGameAnnouncementHelper = new CloudGameAnnouncementHelper(this);
        arrayList.add(cloudGameAnnouncementHelper);
        this.LJIL = cloudGameAnnouncementHelper;
        CGTXLoginBusiness cGTXLoginBusiness = new CGTXLoginBusiness(this);
        arrayList.add(cGTXLoginBusiness);
        this.LJJ = cGTXLoginBusiness;
        CloudGameSidebarHelper cloudGameSidebarHelper = new CloudGameSidebarHelper(this);
        arrayList.add(cloudGameSidebarHelper);
        this.LJJI = cloudGameSidebarHelper;
        CloudGameSubscriptionHelper cloudGameSubscriptionHelper = new CloudGameSubscriptionHelper(this);
        arrayList.add(cloudGameSubscriptionHelper);
        this.LJJIFFI = cloudGameSubscriptionHelper;
        this.LJJII = "";
        this.LJJIIJ = "";
        this.LJJIIJZLJL = "";
        this.LJJIIZ = GameOrientation.LANDSCAPE;
        this.LJJIIZI = -1L;
        this.LJJIJ = 4;
        this.LJJIJIIJIL = CloudGameContext.CloudScene.BASICS;
        this.LJJIJL = true;
        this.LJJJ = "";
    }

    public final void LIZIZ(Integer num, String str, boolean z) {
        if (this.LIZ == null) {
            C1EWE.LIZIZ(4, "LiveCloudGameMiddleWire", "onInitResult event drop, runtime == null");
            return;
        }
        Iterator<AbstractC197420125v> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII(num, str, z);
        }
    }
}

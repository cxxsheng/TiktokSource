package Y;

import X.AbstractC1715550udS;
import X.C0K4F;
import X.C1292670jdO;
import X.C1712510uYY;
import X.C1715530udQ;
import X.C1715560udT;
import X.C1715580udV;
import X.C1715600udX;
import X.C1715640udb;
import X.C1716740ufN;
import X.C1717120ufz;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1740810vIC;
import X.C1744910vOo;
import X.C1750380vXd;
import X.C1754620veT;
import X.C1883600z0V;
import X.C1900090zR6;
import X.C527190KfC;
import X.ComponentCallbacksC1715610udY;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceDetailResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.abtest.EmojiSizeSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ACallableS14S1000000_34 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS14S1000000_34 aCallableS14S1000000_34) {
        IMLog2.LJIIJ(ImPreloadHelper.LIZ, "start preload draft", null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aCallableS14S1000000_34.s0);
        if (conversationLJII != null && !TextUtils.isEmpty(conversationLJII.getDraftContent())) {
            Map<String, C1716740ufN> map = C1712510uYY.LIZJ;
            String str = aCallableS14S1000000_34.s0;
            Intrinsics.checkNotNull(str);
            map.put(str, C1717120ufz.LIZ(conversationLJII.getDraftContent()));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS14S1000000_34 aCallableS14S1000000_34) {
        try {
            HashMap map = new HashMap();
            map.put("im_group_list_other_sort", "2");
            String strLIZJ = C0K4F.LIZJ(map);
            CreatorFansGroupApi api = CreatorFansGroupApi.CC.getAPI();
            String str = aCallableS14S1000000_34.s0;
            ImApi imApi = C1750380vXd.LIZ;
            return api.getOtherPublicGroup(str, strLIZJ, "[\"13\",\"18\"]").get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ImApiUtil$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw C1292670jdO.LIZ(e);
        }
    }

    public static final Object call$5(ACallableS14S1000000_34 aCallableS14S1000000_34) {
        LoadParams.Builder builder = new LoadParams.Builder(null);
        String str = aCallableS14S1000000_34.s0;
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZJ = str;
        loadParams.LJIIJ = "small_animate_emoji";
        builder.LIZJ(Bitmap.Config.ARGB_8888);
        LoadParams loadParams2 = builder.LIZIZ;
        loadParams2.LJIILL = true;
        loadParams2.LJIILJJIL = true;
        builder.LIZIZ(true);
        C1883600z0V.LIZLLL(builder.LIZ());
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS14S1000000_34 aCallableS14S1000000_34) throws ExecutionException, InterruptedException {
        List<ResourceInfo> resourcesList;
        List<ResourceInfo> resourcesList2 = null;
        try {
            ResourceDetailResponse resourceDetailResponse = EmojiApiUtil.LIZIZ.getResourcesDetail(aCallableS14S1000000_34.s0).get();
            if (resourceDetailResponse != null && (resourcesList = resourceDetailResponse.getResourcesList()) != null && !resourcesList.isEmpty()) {
                if (resourceDetailResponse != null) {
                    resourcesList2 = resourceDetailResponse.getResourcesList();
                }
                Intrinsics.checkNotNull(resourcesList2);
                Iterator<ResourceInfo> it = resourcesList2.iterator();
                while (it.hasNext()) {
                    Resources resource = it.next().getResource();
                    if (resource != null) {
                        resource.setAdd(C1740810vIC.LIZIZ(resource.getId()));
                    }
                }
            }
            return resourceDetailResponse;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.StoreManager$getResourcesDetail$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$6(ACallableS14S1000000_34 aCallableS14S1000000_34) {
        C1715560udT c1715560udT;
        Conversation conversationLIZIZ = C1754620veT.LIZ(aCallableS14S1000000_34.s0).LIZIZ();
        if (conversationLIZIZ != null) {
            C1715640udb c1715640udb = ComponentCallbacksC1715610udY.e.get(conversationLIZIZ.getConversationId());
            if (c1715640udb == null || (c1715560udT = c1715640udb.LIZ) == null) {
                String conversationId = conversationLIZIZ.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1715600udX c1715600udX = new C1715600udX(conversationId);
                List<AbstractC1715550udS<?>> list = ComponentCallbacksC1715610udY.c;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1715580udV((AbstractC1715550udS) it.next(), c1715600udX));
                }
                c1715560udT = new C1715560udT(conversationLIZIZ, arrayList);
                c1715600udX.LIZIZ("messageModel");
            }
            c1715560udT.LIZIZ(PreloadScene.BEFORE_ENTER_CHAT);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS14S1000000_34 aCallableS14S1000000_34) {
        Conversation conversationLIZIZ = C1754620veT.LIZ(aCallableS14S1000000_34.s0).LIZIZ();
        if (conversationLIZIZ != null) {
            ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
            C1715640udb c1715640udbLIZ = ComponentCallbacksC1715610udY.LIZ(conversationLIZIZ);
            C1715560udT c1715560udT = c1715640udbLIZ.LIZ;
            C1715530udQ c1715530udQ = c1715640udbLIZ.LIZIZ;
            C1715600udX c1715600udX = c1715640udbLIZ.LIZJ;
            c1715600udX.getClass();
            ImTask.callInBackground("PreloadTaskMonitor_start", new ACallableS0S0110100_34(c1715600udX, false, System.currentTimeMillis(), 1));
            PreloadScene scene = PreloadScene.ENTER_CHAT;
            c1715530udQ.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            Task.call(new ACallableS127S0200000_34(c1715530udQ, scene, 33), ImThreadManager.LJFF());
            c1715560udT.LIZIZ(scene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter chat ");
            sb.append(aCallableS14S1000000_34.s0);
            IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS14S1000000_34 aCallableS14S1000000_34) throws JSONException {
        C1744910vOo c1744910vOo = new C1744910vOo();
        if (!C1900090zR6.LJIILJJIL(aCallableS14S1000000_34.s0) && !C1900090zR6.LJIILLIIL(aCallableS14S1000000_34.s0)) {
            String str = aCallableS14S1000000_34.s0;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String strLJ = C527190KfC.LJ(str);
            if (strLJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCompressFileName is null, photoParam.path=");
                sb.append(aCallableS14S1000000_34.s0);
                IMLog.e("EmojiUploadHelperV2", StringBuilderCache.release(sb));
                c1744910vOo.LIZ = aCallableS14S1000000_34.s0;
                return c1744910vOo;
            }
            String str3 = aCallableS14S1000000_34.s0;
            if (str3 != null) {
                str2 = str3;
            }
            if (C527190KfC.LIZIZ(str2, strLJ) == 2) {
                if (BdMediaFileSystem.getLength(C1740710vI2.LIZJ(), Uri.parse(aCallableS14S1000000_34.s0)) > EmojiSizeSettings.LIZ()) {
                    c1744910vOo.LIZJ = -4L;
                    c1744910vOo.LIZIZ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113eb1);
                } else {
                    c1744910vOo.LIZ = aCallableS14S1000000_34.s0;
                }
                ApmAgent.monitorStatusRate("aweme_im_upload_emoticon_status", 3, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadImageByUri checkUploadEmoji-1 fail,compresspath=");
                sb2.append(strLJ);
                sb2.append(",errorCode=");
                sb2.append(c1744910vOo.LIZJ);
                sb2.append('}');
                IMLog.e("EmojiUploadHelperV2", StringBuilderCache.release(sb2));
                return c1744910vOo;
            }
            c1744910vOo.LIZ = strLJ;
            return c1744910vOo;
        }
        c1744910vOo.LIZ = aCallableS14S1000000_34.s0;
        return c1744910vOo;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS14S1000000_34 r15) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS14S1000000_34.call$3(Y.ACallableS14S1000000_34):java.lang.Object");
    }

    public ACallableS14S1000000_34(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}

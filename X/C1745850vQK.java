package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.bean.BulletCacheData;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeAdapter;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletMsgBlockStatusManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.ImBulletActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745850vQK implements InterfaceC1718840uil {
    public static int LIZJ;
    public static final C1745850vQK LIZ = new C1745850vQK();
    public static final IBulletService LIZIZ = IMBulletService.LJIILIIL();
    public static final int LIZLLL = 1;
    public static final int LJ = 40;
    public static int LJFF = 0;

    @Override // X.InterfaceC1718840uil
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1718840uil
    public final int LIZ() {
        return LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1718840uil
    public final C2323381FqH LJIIJJI() {
        return new C2323381FqH();
    }

    @Override // X.InterfaceC1718840uil
    public final void LIZJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LIZIZ.LIZJ(conversationId);
    }

    @Override // X.InterfaceC1718840uil
    public final void LJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LIZIZ.LJ(conversationId);
    }

    @Override // X.InterfaceC1718840uil
    public final void LJFF(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IBulletService iBulletService = LIZIZ;
        iBulletService.LJII(iBulletService.getBulletCacheData(id));
    }

    @Override // X.InterfaceC1718840uil
    public final Uri LJIILIIL(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return BulletUriBuilder.oldToNew(uri);
    }

    @Override // X.InterfaceC1718840uil
    public final boolean checkGeckoIsExists(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return GeckoUtils.checkIsExists(channel);
    }

    @Override // X.InterfaceC1718840uil
    public final void clearBulletCache(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LIZIZ.clearBulletCache(conversationId);
    }

    @Override // X.InterfaceC1718840uil
    public final void LJII(C1721390ums helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.LIZ(new BottomCardUI(helper.LIZIZ), R.id.b6c, BottomCardUI.class, BottomCardLogic.class, C1730280v1D.class);
    }

    @Override // X.InterfaceC1718840uil
    public final boolean LJIIIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (LIZIZ.getBulletCacheData(id).getChannel().length() == 0) {
            return true;
        }
        return false;
    }

    public static List LJIIZILJ(RecyclerView recyclerView) {
        CellComposeAdapter cellComposeAdapter;
        InterfaceC1713540uaD interfaceC1713540uaD;
        List<InterfaceC1706810uPM> adapterData;
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof CellComposeAdapter) && (cellComposeAdapter = (CellComposeAdapter) adapter) != null && (interfaceC1713540uaD = cellComposeAdapter.c) != null && (adapterData = interfaceC1713540uaD.getAdapterData()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(adapterData, 10));
            Iterator<T> it = adapterData.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1706810uPM) it.next()).LJIIIIZZ().LIZ);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1718840uil
    public final void LJIILJJIL(Context context, Conversation conversation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        BulletMsgBlockStatusManager.LJIIIZ.getClass();
        BulletMsgBlockStatusManager.Companion.LIZ(context, conversation);
    }

    @Override // X.InterfaceC1718840uil
    public final void LJIILLIIL(String id, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(id, "id");
        BulletCacheData bulletCacheData = LIZIZ.getBulletCacheData(id);
        HashMap map = (HashMap) params;
        map.put("channel", bulletCacheData.getChannel());
        map.put("bundle", bulletCacheData.getBundle());
        map.put("bullet_exp", bulletCacheData.LIZIZ);
        map.put("cell_count", String.valueOf(bulletCacheData.LJII));
        map.put(PushMessageHelper.MESSAGE_TYPE, bulletCacheData.LJIIIZ);
        map.put("bullet_count", String.valueOf(bulletCacheData.LJIIIIZZ));
        String str = bulletCacheData.LJIIJ;
        str.toString();
        map.put("card_type", str);
    }

    @Override // X.InterfaceC1718840uil
    public final void LIZLLL(int i, int i2, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LIZIZ.LIZLLL(i, i2, conversationId);
    }

    @Override // X.InterfaceC1718840uil
    public final void LJI(RecyclerView recyclerView, SessionInfo sessionInfo, Pair indexPair) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(indexPair, "indexPair");
        LIZJ = 0;
        int iIntValue = ((Number) indexPair.getFirst()).intValue();
        int iIntValue2 = ((Number) indexPair.getSecond()).intValue();
        List listLJIIZILJ = LJIIZILJ(recyclerView);
        LJIJ(LJFF, recyclerView.getContext(), sessionInfo, null, "preloadIdle", listLJIIZILJ, new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    @Override // X.InterfaceC1718840uil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.util.List r14, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r15, android.content.Context r16) {
        /*
            r13 = this;
            java.lang.String r0 = "list"
            r11 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "sessionInfo"
            r8 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            r7 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r11.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L2b
            boolean r0 = r11 instanceof java.util.Collection
            r3 = 110(0x6e, float:1.54E-43)
            r2 = 0
            if (r0 == 0) goto L2c
            r0 = r11
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2c
        L2b:
            return
        L2c:
            java.util.Iterator r1 = r11.iterator()
        L30:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r1.next()
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            int r0 = r0.getMsgType()
            if (r0 != r3) goto L30
            com.ss.android.ugc.aweme.im.bullet.abmock.ImBulletCardOptions r0 = com.ss.android.ugc.aweme.im.bullet.abmock.ImBulletCardOptions.LIZ
            r0.getClass()
            X.0vQQ r0 = com.ss.android.ugc.aweme.im.bullet.abmock.ImBulletCardOptions.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r5 = r0.LIZLLL()
            X.0vQQ r0 = com.ss.android.ugc.aweme.im.bullet.abmock.ImBulletCardOptions.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r4 = r0.LJ()
            int r1 = r11.size()
            r0 = 6
            int r0 = java.lang.Math.min(r0, r1)
            java.util.List r1 = r11.subList(r2, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L84
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L84
        L77:
            r5 = r4
        L78:
            r6 = -1
            r12 = 0
            java.lang.String r10 = "preloadEnter"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            LJIJ(r6, r7, r8, r9, r10, r11, r12)
            return
        L84:
            java.util.Iterator r2 = r1.iterator()
            r1 = 0
        L89:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r2.next()
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            int r0 = r0.getMsgType()
            if (r0 != r3) goto L89
            int r1 = r1 + 1
            if (r1 >= 0) goto L89
            kotlin.collections.CollectionsKt.throwCountOverflow()
            goto L89
        La3:
            r0 = 3
            if (r1 <= r0) goto L77
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745850vQK.LJIIIIZZ(java.util.List, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, android.content.Context):void");
    }

    @Override // X.InterfaceC1718840uil
    public final void LIZIZ(int i, int i2, ImDynamicPatch imDynamicPatch, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LIZIZ.LIZIZ(i, i2, imDynamicPatch, conversationId);
    }

    @Override // X.InterfaceC1718840uil
    public final void LJIIL(RecyclerView recyclerView, int i, SessionInfo sessionInfo, boolean z, int i2, Pair indexPair) {
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(indexPair, "indexPair");
        List listLJIIZILJ = LJIIZILJ(recyclerView);
        if (i != 0 && !listLJIIZILJ.isEmpty()) {
            int i4 = LIZJ + i;
            LIZJ = i4;
            int i5 = LJ;
            if (i4 < (-i5) || i4 > i5) {
                if (i4 < 0) {
                    i3 = 0;
                } else {
                    i3 = LIZLLL;
                }
                LJFF = i3;
                LIZJ = 0;
                return;
            }
            return;
        }
        if (!z || i2 <= 0) {
            return;
        }
        int iIntValue = ((Number) indexPair.getFirst()).intValue();
        int iIntValue2 = ((Number) indexPair.getSecond()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GhostBulletCacheData:");
        sb.append(iIntValue);
        sb.append(", bottom:");
        sb.append(iIntValue2);
        IMLog.e("GhostBulletCacheData", StringBuilderCache.release(sb));
        LJIJ(0, recyclerView.getContext(), sessionInfo, null, "preloadIdle", LJIIZILJ(recyclerView), new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
    }

    public static void LJIJ(final int i, final Context context, final SessionInfo sessionInfo, final Integer num, final String from, final List msgListData, final Pair pair) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msgListData, "msgListData");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletPreload_");
        sb.append(from);
        ImTask.callInBackground(StringBuilderCache.release(sb), new Callable() { // from class: X.0vQJ
            /* JADX WARN: Removed duplicated region for block: B:155:0x03fa  */
            /* JADX WARN: Removed duplicated region for block: B:156:0x03fd  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0439  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x025b  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 1213
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1745840vQJ.call():java.lang.Object");
            }
        });
    }

    @Override // X.InterfaceC1718840uil
    public final void LJIILL(FragmentActivity activity, String conversationId, String str, int i, Long l, HashMap imDynamicPatch, boolean z, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(imDynamicPatch, "imDynamicPatch");
        if (!(sessionInfo instanceof SessionInfo)) {
            sessionInfo = null;
        }
        Intent intent = new Intent(activity, (Class<?>) ImBulletActivity.class);
        intent.putExtra("open_mode", i);
        intent.putExtra("conversation_id", conversationId);
        intent.putExtra("message_id", str);
        intent.putExtra("time_out", l);
        intent.putExtra("im_dynamic_patch", imDynamicPatch);
        intent.putExtra("forbid_msg_scroll", z);
        intent.putExtra("session_info", sessionInfo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}

package X;

import com.bytedance.ies.im.core.api.def.PlatformEnum$IMBizScene;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.opt.PreloadMessageTask;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.utils.DelayTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.14qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20433714qi implements InterfaceC1703210uJY {
    public final Long LIZIZ() {
        C1747000vSB.b.getClass();
        return C1747000vSB.e;
    }

    public final void LIZ(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        GlobalMsgObserver.a.addObserver(observer);
    }

    public final void LIZJ(PlatformEnum$IMBizScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C20434714qs.a.getClass();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session_list onBizSceneChanged: ");
        sb.append(scene);
        c20437914rO.LIZJ("PlatformManager", StringBuilderCache.release(sb));
        C20437814rN.LIZLLL();
        c20437914rO.LIZJ("PlatformManager", C20436514rA.LIZ());
        SDKManager.a.LIZJ(scene);
        TokenManager.r.LJIIIIZZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.im.core.model.Conversation] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0veU] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.14qe] */
    public static void LJ(final String str, final String str2) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJII = C20433414qf.LIZIZ.LJII(str);
        objectRef.element = LJII;
        if (LJII != 0 && !LJII.isTemp() && !((Conversation) objectRef.element).isWaitingInfo()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTempConversation already valid: ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            c20437914rO.LIZJ("PlatformService", StringBuilderCache.release(sb));
            return;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO2 = C20437914rO.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateTempConversation invalid: ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        c20437914rO2.LIZJ("PlatformService", StringBuilderCache.release(sb2));
        SDKManager.o.getIIMManagerService().getDbTaskManager().LIZIZ(DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14qe
            /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    r4 = this;
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.im.core.model.Conversation> r3 = r1
                    T r0 = r3.element
                    if (r0 != 0) goto L14
                    com.bytedance.im.core.model.IConversationListModel r2 = X.C20433614qh.LJ()
                    java.lang.String r1 = r2
                    java.lang.String r0 = "PlatformService.updateTempConversation"
                    com.bytedance.im.core.model.Conversation r0 = r2.LLJJIJIIJIL(r1, r0)
                    r3.element = r0
                L14:
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.im.core.model.Conversation> r0 = r1
                    T r0 = r0.element
                    if (r0 != 0) goto L1c
                    r0 = 0
                    return r0
                L1c:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
                    boolean r0 = r0.isGroupChat()
                    if (r0 == 0) goto L7d
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.im.core.model.Conversation> r0 = r1
                    T r0 = r0.element
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
                    boolean r0 = r0.isLocal()
                    if (r0 != 0) goto L45
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.im.core.model.Conversation> r0 = r1
                    T r0 = r0.element
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
                    boolean r0 = r0.isWaitingInfo()
                    if (r0 == 0) goto L7d
                L45:
                    java.lang.String r0 = r3
                    boolean r0 = X.C1748690vUu.LIZ(r0)
                    if (r0 == 0) goto L7d
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.im.core.model.Conversation> r0 = r1
                    T r0 = r0.element
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
                    com.bytedance.im.core.model.ConversationCoreInfo r1 = r0.getCoreInfo()
                    if (r1 != 0) goto L61
                    com.bytedance.im.core.model.ConversationCoreInfo r1 = new com.bytedance.im.core.model.ConversationCoreInfo
                    r1.<init>()
                L61:
                    java.lang.String r0 = r1.getName()
                    if (r0 == 0) goto L6d
                    int r0 = r0.length()
                    if (r0 != 0) goto L7d
                L6d:
                    java.lang.String r0 = r3
                    r1.setName(r0)
                    com.bytedance.im.core.model.IConversationListModel r2 = X.C20433614qh.LJ()
                    java.lang.String r1 = r2
                    java.lang.String r0 = r3
                    r2.B1(r1, r0)
                L7d:
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.im.core.model.Conversation> r0 = r1
                    T r0 = r0.element
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20433314qe.LJLJLLL():java.lang.Object");
            }
        }, new ITaskCallback() { // from class: X.0veU
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                String name;
                ConversationCoreInfo coreInfo;
                Conversation conversation = (Conversation) obj;
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updateTempConversation result: ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(str2);
                sb3.append(", ");
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    name = coreInfo.getName();
                } else {
                    name = null;
                }
                sb3.append(name);
                c20437914rO3.LIZJ("PlatformService", StringBuilderCache.release(sb3));
                if (conversation != null) {
                    IConversationListModel iConversationListModelLJ = C20433614qh.LJ();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.LIZ.conversations = new Conversation[]{objectRef.element};
                    builder.withOldReason(6);
                    builder.withNewReason(IMEnum.ConversationChangeReason.CREATE_TEMP);
                    builder.from("updateTempConversation");
                    builder.LIZ.LIZJ = true;
                    iConversationListModelLJ.k1(builder.build());
                }
            }
        });
    }

    public final int LIZLLL(final String conversationId, boolean z, final String str, final long j) {
        final int i;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        final boolean zLJJ = C20433614qh.LJJ();
        synchronized (PreloadMessageTask.LIZ) {
            PreloadMessageTask.LIZIZ++;
            i = PreloadMessageTask.LIZIZ;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session_list preloadForOpen start: ");
        sb.append(conversationId);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(zLJJ);
        sb.append(", ");
        sb.append(i);
        c20437914rO.LIZJ("PlatformService", StringBuilderCache.release(sb));
        if (!zLJJ && z) {
            SDKManager.a.LIZJ(null);
            TokenManager.r.LJIIIIZZ();
        }
        SDKManager sDKManager = SDKManager.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preload_");
        sb2.append(j);
        SDKManager.LIZLLL(new DelayTask(StringBuilderCache.release(sb2), new Runnable() { // from class: X.0veW
            public CallbackRunnable _d_p;
            public final /* synthetic */ int g = 20;

            @Override // java.lang.Runnable
            public final void run() {
                final C20433714qi c20433714qi = this.a;
                final String str2 = conversationId;
                long j2 = j;
                final String str3 = str;
                boolean z2 = zLJJ;
                int i2 = i;
                int i3 = this.g;
                c20433714qi.getClass();
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO2 = C20437914rO.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("preload real: ");
                sb3.append(str2);
                c20437914rO2.LIZJ("PlatformService", StringBuilderCache.release(sb3));
                C20433414qf.LIZIZ.LJIIJJI(j2, new IRequestListener<Conversation>() { // from class: X.0veV
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String string;
                        C20437814rN.LIZLLL();
                        C20437914rO c20437914rO3 = C20437914rO.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("preload conversation error, ");
                        sb4.append(str2);
                        sb4.append(", ");
                        if (iMError != null) {
                            string = iMError.toString();
                        } else {
                            string = null;
                        }
                        sb4.append(string);
                        c20437914rO3.LIZ("PlatformService", StringBuilderCache.release(sb4));
                        C20433714qi c20433714qi2 = c20433714qi;
                        String str4 = str2;
                        String str5 = str3;
                        c20433714qi2.getClass();
                        C20433714qi.LJ(str4, str5);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Boolean boolValueOf;
                        Conversation conversation2 = conversation;
                        C20437814rN.LIZLLL();
                        C20437914rO c20437914rO3 = C20437914rO.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("preload conversation success: ");
                        sb4.append(str2);
                        sb4.append(", ");
                        if (conversation2 != null) {
                            boolValueOf = Boolean.valueOf(conversation2.isTemp());
                        } else {
                            boolValueOf = null;
                        }
                        sb4.append(boolValueOf);
                        c20437914rO3.LIZ("PlatformService", StringBuilderCache.release(sb4));
                        C20433714qi c20433714qi2 = c20433714qi;
                        String str4 = str2;
                        String str5 = str3;
                        c20433714qi2.getClass();
                        C20433714qi.LJ(str4, str5);
                    }
                }, str2);
                if (z2) {
                    SDKMessagePuller.LIZ.LIZLLL(4, "preload");
                }
                PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
                PreloadMessageTask.LIZJ(i2, i3, j2, str2);
            }
        }, 5000L, ExecutorType.DEFAULT));
        return i;
    }
}

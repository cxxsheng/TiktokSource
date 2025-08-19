package Y;

import X.AbstractC1847580y4P;
import X.AbstractC1859050yMu;
import X.C1723450uqC;
import X.C1754680veZ;
import X.C1847130y3g;
import X.C1854550yFe;
import X.C1859550yNi;
import X.C1859560yNj;
import X.C20433414qf;
import X.C20433614qh;
import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACallableS65S0300000_36 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        ((AbstractC1847580y4P) aCallableS65S0300000_36.l0).LJ(aCallableS65S0300000_36.l1, (C1847130y3g) aCallableS65S0300000_36.l2);
        return aCallableS65S0300000_36.l1;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS65S0300000_36 r3) {
        /*
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusReporter r0 = (com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusReporter) r0
            java.lang.Object r2 = r3.l1
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene r2 = (com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene) r2
            java.lang.Object r1 = r3.l2
            com.ss.android.ugc.quota.IBDNetworkTagContextProvider r1 = (com.ss.android.ugc.quota.IBDNetworkTagContextProvider) r1
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene.LOGIN
            if (r2 != r0) goto L3e
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r0.getAccount()
            boolean r0 = r0.isNewUser()
            r3 = 1
            if (r0 != r3) goto L3e
        L20:
            java.lang.String r2 = r2.getValue()
            com.ss.android.ugc.aweme.im.compatible.CommonNetApi r0 = com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil.LIZ
            com.ss.android.ugc.quota.BDNetworkTagManager r0 = com.ss.android.ugc.quota.BDNetworkTagManager.getInstance()
            android.util.Pair r0 = r0.buildBDNetworkTag(r1)
            java.lang.Object r1 = r0.second
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.im.compatible.CommonNetApi r0 = com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil.LIZ
            io.reactivex.Observable r1 = r0.pushUserActiveStatus(r1, r2, r3)
            java.lang.String r0 = "pushUserActiveStatus(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L3e:
            r3 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS65S0300000_36.call$2(Y.ACallableS65S0300000_36):java.lang.Object");
    }

    public static final Object call$3(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        boolean zBooleanValue;
        String str;
        new C1854550yFe();
        SharePackage sharePackage = (SharePackage) aCallableS65S0300000_36.l0;
        IMContact iMContact = (IMContact) aCallableS65S0300000_36.l1;
        Boolean bool = ((ShareParams) aCallableS65S0300000_36.l2).h;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Map<String, String> map = ((ShareParams) aCallableS65S0300000_36.l2).g;
        if (map == null || (str = map.get("platform")) == null) {
            str = "";
        }
        C1854550yFe.LLILZIL(sharePackage, iMContact, zBooleanValue, false, str, "share_panel_more_real_share");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        boolean zBooleanValue;
        String str;
        new C1854550yFe();
        SharePackage sharePackage = (SharePackage) aCallableS65S0300000_36.l0;
        IMContact iMContact = (IMContact) aCallableS65S0300000_36.l1;
        Boolean bool = ((ShareParams) aCallableS65S0300000_36.l2).h;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Map<String, String> map = ((ShareParams) aCallableS65S0300000_36.l2).g;
        if (map == null || (str = map.get("platform")) == null) {
            str = "";
        }
        C1854550yFe.LLILZIL(sharePackage, iMContact, zBooleanValue, false, str, "share_panel_more_real_share");
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        ListIterator listIterator;
        C1754680veZ c1754680veZ = (C1754680veZ) aCallableS65S0300000_36.l0;
        List list = (List) aCallableS65S0300000_36.l1;
        List list2 = (List) aCallableS65S0300000_36.l2;
        c1754680veZ.getClass();
        if (list2 != null && (listIterator = list2.listIterator()) != null) {
            while (listIterator.hasNext()) {
                IMBaseSession iMBaseSession = (IMBaseSession) listIterator.next();
                if (list.contains(iMBaseSession.v)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filter: ");
                    sb.append(iMBaseSession.v);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    listIterator.remove();
                }
            }
        }
        return (List) aCallableS65S0300000_36.l2;
    }

    public static final Object call$0(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        boolean z;
        boolean z2;
        int i;
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = (RipsSessionListMsgReadStateViewModel) aCallableS65S0300000_36.l2;
        List<Conversation> list = (List) aCallableS65S0300000_36.l0;
        ripsSessionListMsgReadStateViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        for (Conversation conversation : list) {
            String conversationId = conversation.getConversationId();
            if (!ripsSessionListMsgReadStateViewModel.a.containsKey(conversationId)) {
                ripsSessionListMsgReadStateViewModel.a.put(conversationId, conversation);
            }
            if (C1859550yNi.LJFF(conversation) == IMBaseSession.Status.HAS_READ) {
                z = true;
            } else {
                z = false;
            }
            C1859560yNj c1859560yNj = ripsSessionListMsgReadStateViewModel.b.get(conversation.getConversationId());
            if (z && c1859560yNj != null && (i = c1859560yNj.LIZIZ) > 0 && c1859560yNj.LIZ == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (C1859550yNi.LJIIIIZZ(conversation) && !z2 && TextUtils.isEmpty(conversation.getDraftContent())) {
                arrayList.add(conversation.getLastMessage());
            }
        }
        if (!arrayList.isEmpty()) {
            final RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel2 = (RipsSessionListMsgReadStateViewModel) aCallableS65S0300000_36.l2;
            RipsSessionListMsgReadStateViewModel.FROM from = (RipsSessionListMsgReadStateViewModel.FROM) aCallableS65S0300000_36.l1;
            if (!ripsSessionListMsgReadStateViewModel2.e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realDoSyncSessionReadStatusDouyin queryMessageSize ");
                sb.append(arrayList.size());
                IMLog.i(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("syncSessionReadStateFromNet from is ");
                sb2.append(from.toString());
                IMLog.i(StringBuilderCache.release(sb2));
                ripsSessionListMsgReadStateViewModel2.e = true;
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                String from2 = from.toString();
                IRequestListener<List<MessageReadStatusModel>> iRequestListener = new IRequestListener<List<MessageReadStatusModel>>() { // from class: X.0ySK
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.LIZJ("SyncSessionReadStatusDouyin Fail");
                        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel3 = ripsSessionListMsgReadStateViewModel2;
                        ripsSessionListMsgReadStateViewModel3.d = false;
                        ripsSessionListMsgReadStateViewModel3.e = false;
                        ripsSessionListMsgReadStateViewModel3.f = true;
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<MessageReadStatusModel> list2) {
                        List<MessageReadStatusModel> list3 = list2;
                        if (list3 != null) {
                            IMLog.i("SyncSessionReadStatusDouyin Success");
                            ripsSessionListMsgReadStateViewModel2.bl1(list3);
                            RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel3 = ripsSessionListMsgReadStateViewModel2;
                            ripsSessionListMsgReadStateViewModel3.d = false;
                            ripsSessionListMsgReadStateViewModel3.e = false;
                            ripsSessionListMsgReadStateViewModel3.f = false;
                        }
                    }
                };
                c20433414qfLIZ.getClass();
                Intrinsics.checkNotNullParameter(from2, "from");
                C20433614qh.LJ().Z0(from2, arrayList, iRequestListener);
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        Message lastMessage;
        SessionListMsgReadStateViewModel sessionListMsgReadStateViewModel = (SessionListMsgReadStateViewModel) aCallableS65S0300000_36.l2;
        List<AbstractC1859050yMu> list = (List) aCallableS65S0300000_36.l0;
        sessionListMsgReadStateViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        for (AbstractC1859050yMu abstractC1859050yMu : list) {
            if (abstractC1859050yMu instanceof IMBaseSession) {
                String strLJIIZILJ = abstractC1859050yMu.LJIIZILJ();
                if (!sessionListMsgReadStateViewModel.a.containsKey(strLJIIZILJ)) {
                    sessionListMsgReadStateViewModel.a.put(strLJIIZILJ, abstractC1859050yMu);
                }
                IMBaseSession iMBaseSession = (IMBaseSession) abstractC1859050yMu;
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMBaseSession.LJIIZILJ());
                if (iMBaseSession.LJJLIIIJL() && !iMBaseSession.LJJLIIIJJI() && conversationLJII != null && TextUtils.isEmpty(conversationLJII.getDraftContent()) && (lastMessage = conversationLJII.getLastMessage()) != null) {
                    arrayList.add(lastMessage);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            final SessionListMsgReadStateViewModel sessionListMsgReadStateViewModel2 = (SessionListMsgReadStateViewModel) aCallableS65S0300000_36.l2;
            SessionListMsgReadStateViewModel.FROM from = (SessionListMsgReadStateViewModel.FROM) aCallableS65S0300000_36.l1;
            if (!sessionListMsgReadStateViewModel2.c) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realDoSyncSessionReadStatusDouyin queryMessageSize ");
                sb.append(arrayList.size());
                IMLog.i(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("syncSessionReadStateFromNet from is ");
                sb2.append(from.toString());
                IMLog.i(StringBuilderCache.release(sb2));
                sessionListMsgReadStateViewModel2.c = true;
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                String from2 = from.toString();
                IRequestListener<List<MessageReadStatusModel>> iRequestListener = new IRequestListener<List<MessageReadStatusModel>>() { // from class: X.0ySJ
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.LIZJ("SyncSessionReadStatusDouyin Fail");
                        sessionListMsgReadStateViewModel2.c = false;
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<MessageReadStatusModel> list2) {
                        List<MessageReadStatusModel> list3 = list2;
                        if (list3 != null) {
                            IMLog.i("SyncSessionReadStatusDouyin Success");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("the result is ");
                            sb3.append(list3);
                            IMLog.i(StringBuilderCache.release(sb3));
                            sessionListMsgReadStateViewModel2.Zk1(list3);
                            sessionListMsgReadStateViewModel2.c = false;
                        }
                    }
                };
                c20433414qfLIZ.getClass();
                Intrinsics.checkNotNullParameter(from2, "from");
                C20433614qh.LJ().Z0(from2, arrayList, iRequestListener);
            }
        }
        return null;
    }

    public ACallableS65S0300000_36(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}

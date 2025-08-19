package X;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModel$load$1;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0xsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840420xsr extends BaseSearchableRelationModelV2 {
    public final ContactParams e;
    public final FilterData.Key f;
    public final IMContactSelectDataConfig g;
    public final ShareIMContactConfigParser h;
    public List<? extends IMContact> i;
    public List<C1840570xt6> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1840590xt8 f3811m;

    @Override // X.InterfaceC1840830xtW
    public final List<C1840570xt6> LIZ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2
    public final List<IMContact> LIZJ() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2
    public final void LIZIZ() {
        C1723450uqC.LIZ().LJJI(this.f3811m);
    }

    @Override // X.InterfaceC1840830xtW
    public final boolean hasMore() {
        if (LJI() && this.h.LJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1840830xtW
    public final void loadMore() {
        if (!this.l) {
            this.l = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewShareDataConfigModel$load$1(this, null), 2, null);
        }
    }

    @Override // X.InterfaceC1840830xtW
    public final void refresh() {
        if (!this.l) {
            this.l = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewShareDataConfigModel$load$1(this, null), 2, null);
        }
    }

    public final boolean LJI() {
        String str;
        ContactParams contactParams;
        ListParams listParams;
        C1840060xsH c1840060xsH;
        IMContactSelectDataConfig iMContactSelectDataConfig = this.g;
        if (iMContactSelectDataConfig != null) {
            str = iMContactSelectDataConfig.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "getMoreShareConfigV2") || ((contactParams = this.e) != null && (listParams = contactParams.LJIIIZ) != null && (c1840060xsH = listParams.LJJIJIIJI) != null && c1840060xsH.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1840830xtW
    public final void resetData() {
        ShareIMContactConfigParser shareIMContactConfigParser = this.h;
        shareIMContactConfigParser.LIZLLL = 0;
        shareIMContactConfigParser.LJ = false;
        Iterator it = ((ArrayList) shareIMContactConfigParser.LIZIZ).iterator();
        while (it.hasNext()) {
            ShareSegmentConfigParser shareSegmentConfigParser = (ShareSegmentConfigParser) it.next();
            Iterator it2 = ((LinkedHashMap) shareSegmentConfigParser.LIZIZ).keySet().iterator();
            while (it2.hasNext()) {
                AbstractC1836530xma abstractC1836530xma = (AbstractC1836530xma) ((LinkedHashMap) shareSegmentConfigParser.LIZIZ).get(it2.next());
                if (abstractC1836530xma != null) {
                    abstractC1836530xma.LJFF();
                }
            }
            ((ArrayList) shareSegmentConfigParser.LIZJ).clear();
            shareSegmentConfigParser.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
            ((LinkedHashMap) shareSegmentConfigParser.LJFF).clear();
            shareSegmentConfigParser.LJIIIIZZ = 0;
            shareSegmentConfigParser.LJI = true;
            shareSegmentConfigParser.LJII = true;
        }
    }

    public final void LJFF(List<? extends List<IMContact>> list) {
        List<C1839780xrp> list2;
        C1839780xrp c1839780xrp;
        String initialLetter;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List list3 = (List) obj;
            IMContactSelectDataConfig iMContactSelectDataConfig = this.g;
            if (iMContactSelectDataConfig != null && (list2 = iMContactSelectDataConfig.LIZ) != null && (c1839780xrp = (C1839780xrp) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null) {
                if (c1839780xrp.LJI) {
                    String str = "";
                    int i3 = 0;
                    for (Object obj2 : list3) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        IMContact iMContact = (IMContact) obj2;
                        if ((iMContact instanceof IMUser) && (initialLetter = ((IMUser) iMContact).getInitialLetter()) != null && !Intrinsics.areEqual(initialLetter, str)) {
                            arrayList.add(new C1840570xt6(new C1840670xtG(initialLetter, null), i3 + size, new ArrayList()));
                            str = initialLetter;
                        }
                        i3 = i4;
                    }
                } else {
                    C1840670xtG c1840670xtG = c1839780xrp.LJFF;
                    if (c1840670xtG != null) {
                        arrayList.add(new C1840570xt6(c1840670xtG, size, list3));
                    }
                }
            }
            size += list3.size();
            i = i2;
        }
        this.j = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.im.core.model.Conversation r11) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1840420xsr.LJII(com.bytedance.im.core.model.Conversation):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0uUd, X.0xt8] */
    public C1840420xsr(ContactParams contactParams, FilterData.Key sourceKey) {
        IMContactSelectDataConfig iMContactSelectDataConfig;
        C1839730xrk c1839730xrk;
        List<C1839750xrm> list;
        Object next;
        IMContactSelectDataConfig iMContactSelectDataConfig2;
        ListParams listParams;
        SearchParams searchParams;
        ListParams listParams2;
        ListParams listParams3;
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        this.e = contactParams;
        this.f = sourceKey;
        InterfaceC383400Etr<IMContact> interfaceC383400Etr = null;
        if (contactParams != null && (listParams3 = contactParams.LJIIIZ) != null) {
            iMContactSelectDataConfig = listParams3.LIZ;
        } else {
            iMContactSelectDataConfig = null;
        }
        this.g = iMContactSelectDataConfig;
        if (sourceKey == FilterData.Key.NONE) {
            if (contactParams != null && (listParams2 = contactParams.LJIIIZ) != null) {
                iMContactSelectDataConfig2 = listParams2.LIZ;
                if (iMContactSelectDataConfig2 == null) {
                }
            }
            iMContactSelectDataConfig2 = new IMContactSelectDataConfig();
        } else {
            if (contactParams != null && (c1839730xrk = contactParams.LJII) != null && (list = c1839730xrk.LIZIZ) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1839750xrm) next).LIZ == this.f) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1839750xrm c1839750xrm = (C1839750xrm) next;
                if (c1839750xrm != null) {
                    iMContactSelectDataConfig2 = c1839750xrm.LIZIZ;
                    if (iMContactSelectDataConfig2 == null) {
                    }
                }
            }
            iMContactSelectDataConfig2 = new IMContactSelectDataConfig();
        }
        this.h = new ShareIMContactConfigParser(iMContactSelectDataConfig2);
        this.i = CollectionsKt__CollectionsKt.emptyList();
        this.j = new ArrayList();
        this.k = true;
        ?? r2 = new InterfaceC1710080uUd() { // from class: X.0xt8
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list2) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list2) {
                IConversationObserver.CC.$default$onLoadMember2(this, str, list2);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onQueryConversationPage(List list2, boolean z, long j, String str, TraceLog traceLog) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list2) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list2) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDissolveConversation(Conversation conversation) {
                this.a.LJII(conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onLeaveConversation(Conversation conversation) {
                this.a.LJII(conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
                this.a.LJII(conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                this.a.LJII(conversation);
            }
        };
        this.f3811m = r2;
        ContactParams contactParams2 = this.e;
        if (contactParams2 != null && (searchParams = contactParams2.LJI) != null) {
            interfaceC383400Etr = searchParams.LIZIZ;
        }
        this.c = interfaceC383400Etr;
        if (contactParams2 != null && (listParams = contactParams2.LJIIIZ) != null && listParams.LJJIJ) {
            C1723450uqC.LIZ().LIZ(r2);
        }
    }
}

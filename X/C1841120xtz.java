package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.picker.params.TitleLeftRenderState;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0xtz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841120xtz extends C1841170xu4 {
    public final List<Conversation> d;
    public final String e;
    public final String f;
    public final ShareParams g;
    public final Function1<Boolean, Unit> h;
    public final MutableStateFlow<C1839300xr3> i;
    public C1838010xoy j;

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        return null;
    }

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final InterfaceC1841320xuJ LJIIJ() {
        return new InterfaceC1841320xuJ() { // from class: X.0xuF
            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1101400eet LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1841800xv5 LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final C0MQ5 LJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJII(InterfaceC1838040xp1 pickerContext) {
                Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJFF(List<C1842120xvb> selectedDataList) {
                Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
                C1838010xoy c1838010xoy = this.LIZ.j;
                if (c1838010xoy != null) {
                    c1838010xoy.LIZJ();
                }
            }
        };
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new C0M2W();
    }

    @Override // X.C1841170xu4
    public final C1841830xv8 LJIJJLI() {
        return new C1841830xv8(false);
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = false;
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final C1841750xv0 LJIIIZ() {
        C1838010xoy c1838010xoy = new C1838010xoy(this.e, this.f, this.g);
        this.j = c1838010xoy;
        C1841750xv0 c1841750xv0 = new C1841750xv0();
        Intrinsics.checkNotNull(c1838010xoy);
        c1841750xv0.LIZ = CollectionsKt__CollectionsJVMKt.listOf(c1838010xoy);
        return c1841750xv0;
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        return new C1843620xy1(C0FEA.LIZ(R.string.__res_0x7f11468e), new InterfaceC572490MQq(this) { // from class: X.0xr1
            public final MutableStateFlow LIZ;

            @Override // X.InterfaceC572490MQq
            public final void LIZ(InterfaceC1838040xp1 interfaceC1838040xp1, List<C1842120xvb> selectedList) {
                Intrinsics.checkNotNullParameter(selectedList, "selectedList");
            }

            @Override // X.InterfaceC572490MQq
            public final MutableStateFlow getStyle() {
                return this.LIZ;
            }

            {
                this.LIZ = this.i;
            }
        }, null, TitleLeftRenderState.LEFT_EMPTY, 472);
    }

    @Override // X.C1841170xu4
    public final void onDestroy() {
        Boolean boolValueOf;
        Function1<Boolean, Unit> function1 = this.h;
        C1838010xoy c1838010xoy = this.j;
        if (c1838010xoy != null) {
            boolValueOf = Boolean.valueOf(c1838010xoy.LJFF);
        } else {
            boolValueOf = null;
        }
        function1.invoke(boolValueOf);
        super.onDestroy();
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        ArrayList arrayList = new ArrayList();
        final List<Conversation> list = this.d;
        arrayList.add(new C0LUG(new C0LU6<Conversation>(list) { // from class: X.0MQD
            public final List<Conversation> LIZ;

            @Override // X.C0LU6
            public final void onInit() {
            }

            @Override // X.C0LU6
            public final void onRelease() {
            }

            @Override // X.C0LU6
            public final Unit LIZIZ() {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Unit LIZJ() {
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list, "data");
                this.LIZ = list;
            }

            @Override // X.C0LU6
            public final Object LIZLLL(List list2, Continuation continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Object LJ(String str, List<? extends Conversation> list2, Continuation<? super C0LUF<Conversation>> continuation) throws Exception {
                C0MQB.LIZIZ();
                throw null;
            }

            @Override // X.C0LU6
            public final Object LJFF(int i, long j, Continuation continuation) {
                return new C0LUA(this.LIZ, false, -1L);
            }

            @Override // X.C0LU6
            public final Object LIZ(int i, String str, long j, Continuation continuation) throws Exception {
                C0MQB.LIZ();
                throw null;
            }
        }, null, null, new C0LUB<Conversation, C1842120xvb>() { // from class: X.0xvY
            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, Conversation conversation, Continuation<? super C1842120xvb> continuation) {
                Conversation conversation2 = conversation;
                IMConversation iMConversationLLLF = ConversationExtKt.LLLF(conversation2);
                String conversationId = conversation2.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                return new C1842120xvb(conversationId, null, conversation2, new C1842150xve(iMConversationLLLF.getConversationAvatar(), (C1838640xpz) null, iMConversationLLLF.getConversationName(), (String) null, (C1838600xpv) null, 58), 114);
            }
        }, 30000, 30000, 70));
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", arrayList, null, null, 12));
        final Conversation conversation = (Conversation) CollectionsKt___CollectionsKt.getOrNull(this.d, 0);
        return new C0MQE(listListOf, CollectionsKt__CollectionsJVMKt.listOf(new C0MQ7(new C0MQC<Conversation>(conversation) { // from class: X.0MQF
            public final Conversation LIZ;

            @Override // X.C0MQC
            public final void onInit() {
            }

            @Override // X.C0MQC
            public final void onRelease() {
            }

            @Override // X.C0MQC
            public final C0LUA LIZ() {
                if (this.LIZ == null) {
                    return new C0LUA(new ArrayList(), false, -1L, null);
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.LIZ);
                return new C0LUA(arrayList2, false, -1L, null);
            }

            {
                this.LIZ = conversation;
            }
        }, new C0LUB<Conversation, C1842120xvb>() { // from class: X.0xvY
            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, Conversation conversation2, Continuation<? super C1842120xvb> continuation) {
                Conversation conversation22 = conversation2;
                IMConversation iMConversationLLLF = ConversationExtKt.LLLF(conversation22);
                String conversationId = conversation22.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                return new C1842120xvb(conversationId, null, conversation22, new C1842150xve(iMConversationLLLF.getConversationAvatar(), (C1838640xpz) null, iMConversationLLLF.getConversationName(), (String) null, (C1838600xpv) null, 58), 114);
            }
        })), 10);
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        C1841250xuC c1841250xuC = new C1841250xuC(null, null, null, null, 1023);
        int iDp2px = UnitUtils.dp2px(44.0d);
        int iDp2px2 = UnitUtils.dp2px(60.0d);
        int iDp2px3 = UnitUtils.dp2px(73.0d) * this.d.size();
        int iDp2px4 = UnitUtils.dp2px(10.0d);
        int i = (int) ((iDp2px + iDp2px2 + iDp2px3 + iDp2px4) * PlatformAbility.LIZIZ.getFont().LJI().LIZIZ);
        int i2 = C1841540xuf.LIZIZ;
        if (i > i2) {
            i = i2;
        }
        c1841250xuC.LIZLLL = Integer.valueOf(i);
        return c1841250xuC;
    }

    public C1841120xtz(List data, String str, ShareParams shareParams, Function1 panelDestoryCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(panelDestoryCallback, "panelDestoryCallback");
        this.d = data;
        this.e = str;
        this.f = "mention_to_group";
        this.g = shareParams;
        this.h = panelDestoryCallback;
        this.i = StateFlowKt.MutableStateFlow(new C1839300xr3());
    }
}

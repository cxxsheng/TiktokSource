package X;

import Y.AObjectS171S0100000_34;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMAILikeMsgBlackListSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0uOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706500uOr extends AbstractC1706290uOW {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3695m;
    public final ReadOnlyProperty n;
    public final ReadOnlyProperty o;
    public final ReadOnlyProperty p;
    public boolean q;
    public RecyclerView r;
    public C1706540uOv s;

    /* renamed from: t, reason: collision with root package name */
    public ChatRoomState f3696t;
    public final Function1<ChatRoomState, Unit> u;
    public final Function1<C558270LoE, Unit> v;

    public final ListLogicApi LJI() {
        return (ListLogicApi) this.i.getValue(this, w[0]);
    }

    public final FormatLoggerServiceLogic LJII() {
        return (FormatLoggerServiceLogic) this.k.getValue(this, w[2]);
    }

    public final FormatPlayServiceLogic LJIIIIZZ() {
        return (FormatPlayServiceLogic) this.p.getValue(this, w[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1706500uOr.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1706500uOr.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1706500uOr.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1706500uOr.class, "sendMsgLoggerLogic", "getSendMsgLoggerLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSendMsgLoggerLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1706500uOr.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1706500uOr.class, "formatInterruptChatServiceLogic", "getFormatInterruptChatServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatInterruptChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C1706500uOr.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.AbstractC1706290uOW
    public final void LJ() {
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        ReadOnlyProperty readOnlyProperty = this.j;
        KProperty<?>[] kPropertyArr = w;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(new AObjectS171S0100000_34((Function1) this.u, 124));
        }
        LiveData<C558270LoE> chatBgChange = ((ChatRoomRootUIApi) this.n.getValue(this, kPropertyArr[4])).getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.removeObserver(new C0K1R(this.v));
        }
        this.q = false;
    }

    @Override // X.AbstractC1706290uOW
    public final void LIZLLL(View componentRoot) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(componentRoot, "componentRoot");
        if ((componentRoot instanceof RecyclerView) && (recyclerView = (RecyclerView) componentRoot) != null) {
            this.r = recyclerView;
            C1706540uOv c1706540uOv = new C1706540uOv(this);
            this.s = c1706540uOv;
            RecyclerView recyclerView2 = this.r;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c1706540uOv);
            }
            RecyclerView recyclerView3 = this.r;
            if (recyclerView3 != null) {
                recyclerView3.setLayoutManager(new LinearLayoutManager(this.b.getContext()));
            }
        }
    }

    @Override // X.AbstractC1706290uOW
    public final boolean LJFF(Message msg) {
        String uuid;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (IMAbAIChatFoundationSetting.LIZIZ() && C1709040uSx.LIZLLL(msg)) {
            Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJI().getAdapterList());
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid, msg.getUuid()) && CommonExtKt.LJJJJ(msg) && C577340Mdt.LIZ(msg)) {
                int[] iArr = IMAILikeMsgBlackListSetting.LIZ;
                if (IMAILikeMsgBlackListSetting.LIZ(Integer.valueOf(msg.getMsgType()))) {
                    return false;
                }
                return C1748690vUu.LIZIZ(C1708980uSr.LIZLLL(msg));
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0241  */
    @Override // X.AbstractC1706290uOW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r18) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1706500uOr.LIZJ(com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706500uOr(View itemView, InjectionAware injectionAware) {
        super(R.id._4q7_res_0x7f0ac75b, itemView, injectionAware);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.i = this.c.LJIIIZ(this, ListLogicApi.class, null);
        this.j = this.c.LJI(this, ChatRoomStateServiceLogic.class, null);
        this.k = this.c.LJI(this, FormatLoggerServiceLogic.class, null);
        this.l = this.c.LJI(this, FormatSendMsgLoggerLogic.class, null);
        this.f3695m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 776));
        this.n = this.c.LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.o = this.c.LJI(this, FormatInterruptChatServiceLogic.class, null);
        this.p = this.c.LJI(this, FormatPlayServiceLogic.class, null);
        this.u = new ALambdaS918S0100000_34(this, 754);
        this.v = new ALambdaS918S0100000_34(this, 753);
    }
}

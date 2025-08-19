package X;

import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.interactivity.api.comment.event.QuickCommentTypeEnum;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FastChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatSyncData;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576570r1I extends ViewModel implements InterfaceC1575530qzc {
    public final C1627510sLS a;
    public final DataCenter b;
    public C1576720r1X c;
    public FixedChatSyncData d;
    public final PropertyOwner<List<IQuickCommentShowWord>> e;
    public final PropertyOwner<Integer> f;
    public final CompositeDisposable g;
    public final PropertyOwner h;
    public final PropertyOwner i;
    public final PropertyOwner<String> j;

    @Override // X.InterfaceC1575530qzc
    public final void onLoginSuccess() {
    }

    @Override // X.InterfaceC1575530qzc
    public final PropertyOwner cd1() {
        return this.h;
    }

    @Override // X.InterfaceC1575530qzc
    public final PropertyOwner jX() {
        return this.i;
    }

    @Override // X.InterfaceC1575530qzc
    public final PropertyOwner ma1() {
        return this.j;
    }

    @Override // X.InterfaceC1575530qzc
    public final FixedChatInfo BZ() {
        FixedChatSyncData fixedChatSyncData = this.d;
        if (fixedChatSyncData != null) {
            return fixedChatSyncData.c;
        }
        return null;
    }

    @Override // X.InterfaceC1575530qzc
    public final boolean kx0() {
        FastChatInfo fastChatInfo;
        FixedChatSyncData fixedChatSyncData = this.d;
        if (fixedChatSyncData == null || (fastChatInfo = fixedChatSyncData.b) == null || !fastChatInfo.a) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.c = null;
        this.g.dispose();
    }

    @Override // X.InterfaceC1575530qzc
    public final boolean OQ() {
        FixedChatInfo fixedChatInfo;
        List<String> list;
        FixedChatSyncData fixedChatSyncData = this.d;
        if (fixedChatSyncData != null && (fixedChatInfo = fixedChatSyncData.c) != null && (list = fixedChatInfo.a) != null) {
            return list.isEmpty();
        }
        return true;
    }

    public final void Yk1() {
        C1578210r3w.LIZ("hideQuickComment");
        this.e.LIZJ(new ArrayList());
        PropertyOwner<Integer> propertyOwner = this.f;
        InterfaceC1576150r0c.LIZ.getClass();
        propertyOwner.LIZJ(0);
    }

    @Override // X.InterfaceC1575530qzc
    public final boolean mW0() {
        FastChatInfo fastChatInfo;
        C1576720r1X c1576720r1X = this.c;
        if (c1576720r1X != null) {
            int i = c1576720r1X.LIZ;
            InterfaceC1576150r0c.LIZ.getClass();
            if (i == 2) {
                return true;
            }
        }
        FixedChatSyncData fixedChatSyncData = this.d;
        if (fixedChatSyncData != null && (fastChatInfo = fixedChatSyncData.b) != null && fastChatInfo.a) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1575530qzc
    public final String ry() {
        String str;
        C1576720r1X c1576720r1X = this.c;
        if (c1576720r1X == null || (str = c1576720r1X.LIZJ) == null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119710);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        return str;
    }

    @Override // X.InterfaceC1575530qzc
    public final List<IQuickCommentShowWord> YW0(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentQuickComment, isFixed:");
        sb.append(mW0());
        sb.append(", isPortrait");
        sb.append(z);
        C1578210r3w.LIZ(StringBuilderCache.release(sb));
        if (!mW0() && !z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return (List) this.h.c;
    }

    @Override // X.InterfaceC1575530qzc
    public final void E00(IQuickCommentShowWord content) {
        boolean z;
        Intrinsics.checkNotNullParameter(content, "content");
        C1575810r04 c1575810r04 = new C1575810r04(content.getContent());
        int source = content.getSource();
        InterfaceC1576150r0c.LIZ.getClass();
        if (source == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c1575810r04.LIZIZ = QuickCommentTypeEnum.QUICK_COMMENT_MATCH;
        }
        if (content.getSource() == 3) {
            c1575810r04.LIZIZ = QuickCommentTypeEnum.QUICK_COMMENT_OGC_FIXED;
        }
        this.b.lambda$put$1("cmd_do_send_message", c1575810r04);
        if (content.getSource() == 1) {
            this.c = null;
            Yk1();
        }
    }

    public final void Zk1(InterfaceC1576150r0c showEvent) {
        List<IQuickCommentShowWord> words;
        Intrinsics.checkNotNullParameter(showEvent, "showEvent");
        C1578210r3w.LIZ("showQuickComment");
        showEvent.getDuration();
        System.currentTimeMillis();
        this.e.LIZJ(showEvent.getWords());
        this.f.LIZJ(Integer.valueOf(showEvent.getType()));
        int type = showEvent.getType();
        InterfaceC1576150r0c.LIZ.getClass();
        if ((type == 1 || type == 3) && (words = showEvent.getWords()) != null) {
            Iterator<T> it = words.iterator();
            while (it.hasNext()) {
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_hot_message_sample_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("prompt", ((IQuickCommentShowWord) it.next()).getContent())), IRoom.class, C274780Aj3.class);
            }
        }
    }

    public C1576570r1I(DataCenter dataCenter, C1627510sLS roomContext) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa;
        WRDSManager value;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = roomContext;
        this.b = dataCenter;
        PropertyOwner<List<IQuickCommentShowWord>> propertyOwner = new PropertyOwner<>(new ArrayList());
        this.e = propertyOwner;
        InterfaceC1576150r0c.LIZ.getClass();
        PropertyOwner<Integer> propertyOwner2 = new PropertyOwner<>(0);
        this.f = propertyOwner2;
        boolean z = C1576630r1O.LIZ;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(roomContext)) != null && (interfaceC1702406epGa = roomDataContext.Ga()) != null && (value = interfaceC1702406epGa.getValue()) != null) {
            C1423640n2d c1423640n2d = (C1423640n2d) C1579260r5d.LIZ(value, AFLambdaS328S0000000_30.get$arr$(399));
            Disposable disposableSubscribe = ((WRDSSettingItem) c1423640n2d.c.LIZ(c1423640n2d, C1423640n2d.d[0])).LJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 894), 402));
            if (disposableSubscribe != null) {
                compositeDisposable.add(disposableSubscribe);
            }
            C1423630n2c c1423630n2c = (C1423630n2c) C1579260r5d.LIZ(value, AFLambdaS328S0000000_30.get$arr$(400));
            Disposable disposableSubscribe2 = ((WRDSSettingItem) c1423630n2c.c.LIZ(c1423630n2c, C1423630n2c.d[0])).LJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 895), 402));
            if (disposableSubscribe2 != null) {
                compositeDisposable.add(disposableSubscribe2);
            }
        }
        Disposable disposableSubscribe3 = RxBus.LIZJ().LIZIZ(SendCommentResult.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 896), 402));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe3);
        this.h = propertyOwner;
        this.i = propertyOwner2;
        this.j = new PropertyOwner<>("");
    }
}

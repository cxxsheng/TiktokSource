package com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel;

import X.C0C07;
import X.C0PWP;
import X.C270760AcZ;
import X.InterfaceC1162704Zy;
import X.InterfaceC268750AYk;
import X.InterfaceC659110PmU;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.MidiSkinList;
import com.bytedance.android.live.ktv.common.model.api.TagList;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.AddKTVDressContent;
import com.bytedance.android.livesdk.message.model.ChangeKTVDressContent;
import com.bytedance.android.livesdk.message.model.KTVDressMessageType;
import com.bytedance.android.livesdk.message.model.KtvDressMessage;
import com.bytedance.android.livesdkapi.depend.message.AddDressPrompt;
import com.bytedance.android.livesdkapi.depend.message.DressPageItemCommon;
import com.bytedance.android.livesdkapi.depend.message.GetDressPageListMode;
import com.bytedance.android.livesdkapi.depend.message.KTVDressType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressPageItem;
import com.bytedance.android.livesdkapi.depend.message.TagDressPageItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvDressViewModel extends ViewModel implements InterfaceC659110PmU, OnMessageListener {
    public static final /* synthetic */ int i = 0;
    public final MutableLiveData<TagList> a = new MutableLiveData<>();
    public final MutableLiveData<MidiSkinList> b = new MutableLiveData<>();
    public final MutableLiveData<MidiSkinDressInfo> c = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Integer>> d = new MutableLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1145));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(85));
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC659110PmU
    public final TagList PV0() {
        return this.a.getValue();
    }

    @Override // X.InterfaceC659110PmU
    public final MidiSkinList a31() {
        return this.b.getValue();
    }

    @Override // X.InterfaceC659110PmU
    public final boolean Im() {
        KtvContext.L1.getClass();
        if (C0PWP.LJI().hl1().getValue() != null && !Intrinsics.areEqual(C0PWP.LJI().hl1().getValue(), C0C07.LJIIJ.LIZ())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC659110PmU
    public final TagDressPageItem jH0() {
        List<TagDressPageItem> tags;
        TagList value = this.a.getValue();
        Object obj = null;
        if (value == null || (tags = value.getTags()) == null) {
            return null;
        }
        Iterator<T> it = tags.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DressPageItemCommon dressPageItemCommon = ((TagDressPageItem) next).common;
            if (dressPageItemCommon != null && dressPageItemCommon.isSelected) {
                obj = next;
                break;
            }
        }
        return (TagDressPageItem) obj;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        IMessageManager iMessageManager;
        DataCenter dataCenter = (DataCenter) this.g.getValue();
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        ((CompositeDisposable) this.h.getValue()).clear();
        super.onCleared();
    }

    @Override // X.InterfaceC659110PmU
    public final MidiSkinDressPageItem pd1() {
        List<MidiSkinDressPageItem> midiSkins;
        MidiSkinList value = this.b.getValue();
        Object obj = null;
        if (value == null || (midiSkins = value.getMidiSkins()) == null) {
            return null;
        }
        Iterator<T> it = midiSkins.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DressPageItemCommon dressPageItemCommon = ((MidiSkinDressPageItem) next).common;
            if (dressPageItemCommon != null && dressPageItemCommon.isSelected) {
                obj = next;
                break;
            }
        }
        return (MidiSkinDressPageItem) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    @Override // X.InterfaceC659110PmU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Mj() {
        /*
            r8 = this;
            X.0PWP r1 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r1.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            boolean r0 = r0.Fl1()
            if (r0 == 0) goto L72
            r1.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.ol1()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.getValue()
            X.0PSh r0 = (X.InterfaceC649360PSh) r0
            if (r0 == 0) goto L72
            X.0PVZ r0 = r0.getCurState()
            if (r0 == 0) goto L72
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.LIZIZ()
            if (r0 == 0) goto L72
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L72
            long r4 = r0.LJIILIIL()
        L3a:
            java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = r8.e
            java.lang.Object r1 = r0.getValue()
            X.0AYk r1 = (X.InterfaceC268750AYk) r1
            kotlin.Lazy r0 = r8.f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            long r2 = r0.getId()
            kotlin.jvm.internal.ALambdaS889S0100000_5 r6 = new kotlin.jvm.internal.ALambdaS889S0100000_5
            r0 = 143(0x8f, float:2.0E-43)
            r6.<init>(r8, r0)
            r0 = 77
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r7 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r7 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r7
            io.reactivex.disposables.Disposable r1 = r1.LIZ(r2, r4, r6, r7)
            if (r1 == 0) goto L71
            kotlin.Lazy r0 = r8.h
            java.lang.Object r0 = r0.getValue()
            io.reactivex.disposables.CompositeDisposable r0 = (io.reactivex.disposables.CompositeDisposable) r0
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L71:
            return
        L72:
            r4 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel.KtvDressViewModel.Mj():void");
    }

    public KtvDressViewModel() {
        IMessageManager iMessageManager;
        IMessageManager iMessageManager2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1144));
        this.g = lazy;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1143));
        DataCenter dataCenter = (DataCenter) lazy.getValue();
        if (dataCenter != null && (iMessageManager2 = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager2.removeMessageListener(MessageType.KTV_DRESS_MESSAGE.getIntType(), this);
        }
        DataCenter dataCenter2 = (DataCenter) lazy.getValue();
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.KTV_DRESS_MESSAGE.getIntType(), this);
        }
    }

    @Override // X.InterfaceC659110PmU
    public final void aX0() {
        KtvContext.L1.getClass();
        boolean zFl1 = C0PWP.LJI().Fl1();
        int value = KTVDressType.KTV_DRESS_TYPE_TAG.getValue();
        GetDressPageListMode getDressPageListMode = GetDressPageListMode.LIST_MODE_FULL;
        int value2 = getDressPageListMode.getValue();
        System.currentTimeMillis();
        Disposable disposableLIZIZ = ((InterfaceC268750AYk) this.e.getValue()).LIZIZ(((IRoom) this.f.getValue()).getId(), value, value2, zFl1, new ALambdaS889S0100000_5(this, 141), AFLambdaS354S0000000_2.get$arr$(75));
        if (disposableLIZIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, (CompositeDisposable) this.h.getValue());
        }
        if (C0PWP.LJIIIZ()) {
            int value3 = KTVDressType.KTV_DRESS_TYPE_MIDI_SKIN.getValue();
            int value4 = getDressPageListMode.getValue();
            System.currentTimeMillis();
            Disposable disposableLIZIZ2 = ((InterfaceC268750AYk) this.e.getValue()).LIZIZ(((IRoom) this.f.getValue()).getId(), value3, value4, zFl1, new ALambdaS889S0100000_5(this, 142), AFLambdaS354S0000000_2.get$arr$(76));
            if (disposableLIZIZ2 != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ2, (CompositeDisposable) this.h.getValue());
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        KtvDressMessage ktvDressMessage;
        String str;
        AddDressPrompt addDressPrompt;
        AddDressPrompt addDressPrompt2;
        String str2 = null;
        l = null;
        Long l = null;
        if ((iMessage instanceof KtvDressMessage) && (ktvDressMessage = (KtvDressMessage) iMessage) != null) {
            int messageType = ktvDressMessage.getMessageType();
            if (messageType == KTVDressMessageType.TYPE_ADD.getValue()) {
                AddKTVDressContent addDressContent = ktvDressMessage.getAddDressContent();
                if (addDressContent != null && (addDressPrompt = addDressContent.addDressPrompt) != null && addDressPrompt.hasAddDress) {
                    KtvContext.L1.getClass();
                    InterfaceC1162704Zy<Long> interfaceC1162704ZyHl1 = C0PWP.LJI().hl1();
                    AddKTVDressContent addDressContent2 = ktvDressMessage.getAddDressContent();
                    if (addDressContent2 != null && (addDressPrompt2 = addDressContent2.addDressPrompt) != null) {
                        l = addDressPrompt2.addDressVersion;
                    }
                    interfaceC1162704ZyHl1.setValue(l);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
                    KtvLoggerHelper.LJJII(linkedHashMap);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_resource_info_show", linkedHashMap, IRoom.class);
                    return;
                }
                return;
            }
            if (messageType != KTVDressMessageType.TYPE_CHANGE.getValue()) {
                return;
            }
            ChangeKTVDressContent changeDressContent = ktvDressMessage.getChangeDressContent();
            if (changeDressContent != null) {
                str = changeDressContent.changeGlobalDressToast;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) || C270760AcZ.LJIIIIZZ()) {
                return;
            }
            ChangeKTVDressContent changeDressContent2 = ktvDressMessage.getChangeDressContent();
            if (changeDressContent2 != null) {
                str2 = changeDressContent2.changeGlobalDressToast;
            }
            ToastUtil.centerToast(str2);
        }
    }

    @Override // X.InterfaceC659110PmU
    public final void cw(LifecycleOwner lifecycleOwner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC659110PmU
    public final void hT(LifecycleOwner lifecycleOwner, AObjectS145S0100000_5 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC659110PmU
    public final void y10(LifecycleOwner lifecycleOwner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.observe(lifecycleOwner, observer);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    @Override // X.InterfaceC659110PmU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void VA(final int r15, final int r16, int r17, java.lang.String r18, java.lang.String r19) {
        /*
            r14 = this;
            java.lang.String r0 = "fromDressId"
            r5 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "toDressId"
            r6 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0PWP r1 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r1.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            boolean r8 = r0.Fl1()
            if (r8 == 0) goto L83
            r1.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.ol1()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r0.getValue()
            X.0PSh r0 = (X.InterfaceC649360PSh) r0
            if (r0 == 0) goto L83
            X.0PVZ r0 = r0.getCurState()
            if (r0 == 0) goto L83
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.LIZIZ()
            if (r0 == 0) goto L83
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L83
            long r9 = r0.LJIILIIL()
        L48:
            java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = r14.e
            java.lang.Object r1 = r0.getValue()
            X.0AYk r1 = (X.InterfaceC268750AYk) r1
            kotlin.Lazy r0 = r14.f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            long r2 = r0.getId()
            com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel.KtvDressViewModel$changeDress$1 r12 = new com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel.KtvDressViewModel$changeDress$1
            r7 = r16
            r4 = r15
            r12.<init>()
            r0 = 74
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r13 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r13 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r13
            r11 = r17
            io.reactivex.disposables.Disposable r1 = r1.LIZJ(r2, r4, r5, r6, r7, r8, r9, r11, r12, r13)
            if (r1 == 0) goto L82
            kotlin.Lazy r0 = r14.h
            java.lang.Object r0 = r0.getValue()
            io.reactivex.disposables.CompositeDisposable r0 = (io.reactivex.disposables.CompositeDisposable) r0
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L82:
            return
        L83:
            r9 = 0
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel.KtvDressViewModel.VA(int, int, int, java.lang.String, java.lang.String):void");
    }
}

package com.bytedance.android.livesdk.interactivity.imagerecognition;

import X.C04YG;
import X.C078C;
import X.C0B0F;
import X.C1624480sGZ;
import X.C1624620sGn;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC918970Zue;
import Y.AComparatorS59S0000000_5;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.imagerecognition.util.ImageRecognitionUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamRecognitionCandidate;
import com.bytedance.android.livesdkapi.depend.model.live.StreamRecognitionContainers;
import com.bytedance.android.livesdkapi.depend.model.live.imagerecognition.StreamRecognitionResponse;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.android.livesdkapi.imagerecognition.ScaleConfig;
import com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ImageRecognitionServiceWidget extends RoomRecyclableWidget {
    public ImageRecognitionTask a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ((HashMap) C1624620sGn.LIZ).clear();
        ImageRecognitionTask imageRecognitionTask = this.a;
        if (imageRecognitionTask != null) {
            imageRecognitionTask.LIZ();
        }
        this.a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0sGr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onImageRecognitionEvent(X.C1624480sGZ r18) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionServiceWidget.onImageRecognitionEvent(X.0sGZ):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
        C078C value2;
        InterfaceC1162204Zt<Room> room;
        Room value3;
        RoomOthersData roomOthersData;
        StreamRecognitionContainers recognitionContainers;
        List<StreamRecognitionCandidate> listSortedWith;
        Integer numValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value3 = room.getValue()) != null && (roomOthersData = value3.others) != null && (recognitionContainers = roomOthersData.getRecognitionContainers()) != null) {
            List<StreamRecognitionCandidate> list = recognitionContainers.recognitionCandidates;
            if (list != null) {
                listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS59S0000000_5(9));
            } else {
                listSortedWith = null;
            }
            recognitionContainers.recognitionCandidates = listSortedWith;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recognitionCandidate num is ");
            if (listSortedWith != null) {
                numValueOf = Integer.valueOf(listSortedWith.size());
            }
            sb.append(numValueOf);
            C0B0F.LIZIZ(StringBuilderCache.release(sb));
        }
        C1624620sGn.LIZ(1, new ImageRecognitionBusiness() { // from class: X.0sGj
            @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
            public final void onInjectExtra(Context context, ImageRecognitionEntry entry, StreamRecognitionResponse res, Map<String, Object> extra) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                Intrinsics.checkNotNullParameter(res, "res");
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
            public final ScaleConfig getScaleConfig() {
                return C1624610sGm.LJ(1);
            }

            @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
            public final ImageRecognitionButton provide(ImageRecognitionEntry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                return new ImageRecognitionButton(entry) { // from class: X.0sGd
                    public final ImageRecognitionEntry LIZ;
                    public final PluginProperty<Boolean> LIZIZ;
                    public final int LIZJ;
                    public final int LIZLLL;
                    public final int LJ;

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final String getBtmToken(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        return null;
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final int getDescRes() {
                        return this.LIZLLL;
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final int getIconRes() {
                        return this.LJ;
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final int getScene() {
                        return this.LIZJ;
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final boolean canShowRedDot() {
                        if (this.LIZ == ImageRecognitionEntry.LongPressPanel && !this.LIZIZ.LIZ().booleanValue()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final void onHide() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SimilarAnchorButton onDismiss entry=");
                        sb2.append(this.LIZ);
                        C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final void onShow() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SimilarAnchorButton onShow entry=");
                        sb2.append(this.LIZ);
                        C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final boolean canShow() {
                        InterfaceC1618680s7D value4;
                        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
                        RoomContext roomContextLIZLLL2;
                        InterfaceC1162204Zt<Room> room2;
                        Room value5;
                        User owner;
                        Boolean boolValueOf = null;
                        boolean z = true;
                        if (C442650HHg.LIZIZ() && ((roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room2 = roomContextLIZLLL2.getRoom()) == null || (value5 = room2.getValue()) == null || value5.hasCommerceGoods() || ((owner = value5.getOwner()) != null && owner.isWithCommercePermission()))) {
                            return false;
                        }
                        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL3 != null && (interfaceC1702406epNl1 = roomContextLIZLLL3.nl1()) != null) {
                            value4 = interfaceC1702406epNl1.getValue();
                        } else {
                            value4 = null;
                        }
                        if ((value4 instanceof InterfaceC1618680s7D) && value4 != null) {
                            int iV1 = value4.v1(0);
                            int iV12 = value4.v1(19);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("commonSlotComponentId=");
                            sb2.append(iV1);
                            sb2.append(" microAppSlotComponentId=");
                            sb2.append(iV12);
                            C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                            if (iV1 == -1 && iV12 == -1) {
                                z = false;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        } else {
                            C0B0F.LIZ("toolbarLoader is null");
                        }
                        return Intrinsics.areEqual(boolValueOf, Boolean.FALSE);
                    }

                    {
                        int i;
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        this.LIZ = entry;
                        this.LIZIZ = new PluginProperty<>("live_reg_similar_anchor_red_dot", Boolean.FALSE);
                        this.LIZJ = 1;
                        this.LIZLLL = R.string.__res_0x7f11ad6b;
                        int i2 = C1624530sGe.LIZ[entry.ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                i = 0;
                            } else {
                                i = R.drawable.__res_0x7f0869cf;
                            }
                        } else {
                            i = R.drawable.__res_0x7f086b47;
                        }
                        this.LJ = i;
                    }

                    @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                    public final void onClick(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SimilarAnchorButton onClick entry=");
                        sb2.append(this.LIZ);
                        C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                        if (canShowRedDot()) {
                            PluginProperty<Boolean> pluginProperty = this.LIZIZ;
                            Boolean bool = Boolean.TRUE;
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, bool);
                        }
                    }
                };
            }
        });
        if (PluginType.Search.isInstalled()) {
            IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
            if (iHostAction != null) {
                iHostAction.registerLynxPhotoSearchResult();
            }
            C1624620sGn.LIZ(2, new ImageRecognitionBusiness() { // from class: X.0sGi
                @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
                public final ScaleConfig getScaleConfig() {
                    return C1624610sGm.LJ(2);
                }

                @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
                public final ImageRecognitionButton provide(ImageRecognitionEntry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    return new ImageRecognitionButton(entry) { // from class: X.0sGc
                        public final ImageRecognitionEntry LIZ;
                        public final PluginProperty<Boolean> LIZIZ;
                        public final int LIZJ;
                        public final int LIZLLL;
                        public final int LJ;

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final int getDescRes() {
                            return this.LIZLLL;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final int getIconRes() {
                            return this.LJ;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final int getScene() {
                            return this.LIZJ;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final boolean canShowRedDot() {
                            if (this.LIZ == ImageRecognitionEntry.LongPressPanel && !this.LIZIZ.LIZ().booleanValue()) {
                                return true;
                            }
                            return false;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final void onHide() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SimilarGoodsButton onDismiss entry=");
                            sb2.append(this.LIZ);
                            C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final void onShow() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SimilarGoodsButton onShow entry=");
                            sb2.append(this.LIZ);
                            C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final boolean canShow() {
                            InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
                            InterfaceC1162204Zt<Room> room2;
                            Room value4;
                            User owner;
                            InterfaceC1618680s7D value5 = null;
                            if (C442650HHg.LIZIZ()) {
                                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                if (roomContextLIZLLL2 == null || (room2 = roomContextLIZLLL2.getRoom()) == null || (value4 = room2.getValue()) == null) {
                                    return false;
                                }
                                if (value4.hasCommerceGoods() || ((owner = value4.getOwner()) != null && owner.isWithCommercePermission())) {
                                    return true;
                                }
                                return false;
                            }
                            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL3 != null && (interfaceC1702406epNl1 = roomContextLIZLLL3.nl1()) != null) {
                                value5 = interfaceC1702406epNl1.getValue();
                            }
                            if ((value5 instanceof InterfaceC1618680s7D) && value5 != null) {
                                return value5.oe(1);
                            }
                            C0B0F.LIZ("toolbar loader is null");
                            return false;
                        }

                        {
                            int i;
                            Intrinsics.checkNotNullParameter(entry, "entry");
                            this.LIZ = entry;
                            this.LIZIZ = new PluginProperty<>("live_rec_similar_goods_red_dot", Boolean.FALSE);
                            this.LIZJ = 2;
                            this.LIZLLL = R.string.__res_0x7f11acc5;
                            int i2 = C1624540sGf.LIZ[entry.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    i = 0;
                                } else {
                                    i = R.drawable.__res_0x7f086b7d;
                                }
                            } else {
                                i = R.drawable.__res_0x7f086b25;
                            }
                            this.LJ = i;
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final void onClick(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SimilarGoodsButton onClick entry=");
                            sb2.append(this.LIZ);
                            C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                            if (canShowRedDot()) {
                                PluginProperty<Boolean> pluginProperty = this.LIZIZ;
                                Boolean bool = Boolean.TRUE;
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, bool);
                            }
                        }

                        @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton
                        public final String getBtmToken(View v) {
                            String str;
                            Intrinsics.checkNotNullParameter(v, "v");
                            int i = C1624540sGf.LIZ[this.LIZ.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    str = "a1128.b3295.c79415.d596504";
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                str = "a1128.b83869.c484205.d71636";
                            }
                            ImageRecognitionUtil.LIZ.getClass();
                            String strLIZJ = ImageRecognitionUtil.LIZJ(v, str);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SimilarGoodsButton createBtmToken ");
                            sb2.append(strLIZJ);
                            sb2.append(" entry=");
                            sb2.append(this.LIZ);
                            C0B0F.LIZIZ(StringBuilderCache.release(sb2));
                            return strLIZJ;
                        }
                    };
                }

                @Override // com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness
                public final void onInjectExtra(Context context, ImageRecognitionEntry entry, StreamRecognitionResponse res, Map<String, Object> extra) {
                    Object obj;
                    Object string;
                    String string2;
                    String secUid;
                    User owner;
                    String ownerUserIdString;
                    InterfaceC1162204Zt<Room> room2;
                    Uri uri;
                    Object obj2;
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    Intrinsics.checkNotNullParameter(res, "res");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    extra.put("enter_from", "ecom_photo_search_find_similar_live_identify_prod");
                    int i = C1624550sGg.LIZ[entry.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            obj = "unknown";
                        } else {
                            obj = "ecom_photo_search_live_identify_prod_clear_screen";
                        }
                    } else {
                        obj = "ecom_photo_search_live_identify_prod_long_press";
                    }
                    extra.put("search_entrance", obj);
                    extra.put("search_channel", "ecom_multi_modality_search");
                    String str = res.containerSchema;
                    Room value4 = null;
                    if (str != null && (uri = Uri.parse(str)) != null) {
                        if (AnnieBusinessUtil.isNewAnnie(context, uri, BulletMixSwitch.ContainerType.POPUP)) {
                            obj2 = "AnnieX Live Dialog";
                        } else {
                            obj2 = "Annie Dialog";
                        }
                        extra.put("dialog_tag", obj2);
                    }
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null) {
                        value4 = room2.getValue();
                    }
                    String str2 = "0";
                    if (value4 == null || (string = Long.valueOf(value4.getRoomId()).toString()) == null) {
                        string = "0";
                    }
                    extra.put("room_id", string);
                    HashMap map = new HashMap();
                    if (value4 == null || (string2 = Long.valueOf(value4.getRoomId()).toString()) == null) {
                        string2 = "0";
                    }
                    map.put("room_id", string2);
                    if (value4 != null && (ownerUserIdString = value4.getOwnerUserIdString()) != null) {
                        str2 = ownerUserIdString;
                    }
                    map.put("author_id", str2);
                    if (value4 == null || (owner = value4.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
                        secUid = "";
                    }
                    map.put("anchor_sec_id", secUid);
                    extra.put(MiPushMessage.KEY_EXTRA, map);
                }
            });
        } else {
            C0B0F.LIZ("search plugin has not installed yet");
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1624480sGZ.class).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 734), 335));
        if (!LivePluginProperties.LIVE_ALREADY_SHOW_IMAGE_RECOGNITION_GUIDE.LIZ().booleanValue()) {
            RoomContext dataContext = getDataContext();
            if (dataContext == null || (interfaceC1162704ZyIl12 = dataContext.Il1()) == null || (value2 = interfaceC1162704ZyIl12.getValue()) == null || value2.gc(EXTERNAL_CONFIG_TYPE.Gesture, "longPress", true)) {
                RoomContext dataContext2 = getDataContext();
                if (dataContext2 == null || (interfaceC1162704ZyIl1 = dataContext2.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || value.gc(EXTERNAL_CONFIG_TYPE.Guide, "longPressGuide", true)) {
                    C0B0F.LIZIZ("show long press guide in 10 seconds");
                    ((InterfaceC918970Zue) Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS890S0100000_6(this, 569), 335));
                }
            }
        }
    }
}

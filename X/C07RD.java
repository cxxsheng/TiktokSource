package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceRequestExplainingProducts;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.LiveRealTimePlaybackSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.ParticipateHourRankSettingItem;
import com.bytedance.android.livesdk.chatroom.ui.setting.RecordReplayHighlightsSetting;
import com.bytedance.android.livesdk.chatroom.ui.setting.SyncCommerceExplainingToProductDetailPage;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RD {
    public final InterfaceC1950507dk LIZ;
    public Room LIZIZ;
    public DataCenter LIZJ;
    public Context LIZLLL;
    public LiveMode LJ;

    public final List<Object> LIZIZ() {
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        LiveMode value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null && (value = interfaceC1702306eoYl1.getValue()) != null) {
            this.LJ = value;
        }
        ArrayList arrayList = new ArrayList();
        final InterfaceC1950507dk interfaceC1950507dk = this.LIZ;
        arrayList.add(new C18495076c(interfaceC1950507dk) { // from class: X.05Zh
            /* JADX WARN: Illegal instructions before constructor call */
            {
                boolean z;
                Intrinsics.checkNotNullParameter(interfaceC1950507dk, "ability");
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3d4);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                String strLIZ = C1415905Zi.LIZ();
                if (C1415905Zi.LIZ().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                super(strLJJIII, strLIZ, z, 4);
                this.n = new ACListenerS40S0100000_2(interfaceC1950507dk, 628);
            }
        });
        final InterfaceC1950507dk interfaceC1950507dk2 = this.LIZ;
        arrayList.add(new C18495076c(interfaceC1950507dk2) { // from class: X.05BY
            /* JADX WARN: Illegal instructions before constructor call */
            {
                String strLJJIII;
                Intrinsics.checkNotNullParameter(interfaceC1950507dk2, "ability");
                if (LiveFlavorUtils.isDouyin) {
                    strLJJIII = "拉黑与禁言设置";
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3d3);
                }
                Intrinsics.checkNotNull(strLJJIII);
                super(strLJJIII, null, false, 14);
                this.n = new ACListenerS40S0100000_2(interfaceC1950507dk2, 627);
            }
        });
        return arrayList;
    }

    public C07RD(InterfaceC1950507dk listDialogAbility) {
        Intrinsics.checkNotNullParameter(listDialogAbility, "listDialogAbility");
        this.LIZ = listDialogAbility;
        this.LJ = LiveMode.UNDEFINED;
    }

    public static C1879407Hp LIZLLL(String str) {
        return new C1879407Hp(str, 14.0f, new Rect(16, 14, 0, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(java.lang.Class<?> r11) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07RD.LIZJ(java.lang.Class):boolean");
    }

    public final void LIZ(Class cls, List list) throws IllegalAccessException, InstantiationException {
        Object objNewInstance;
        boolean z;
        if (LIZJ(cls)) {
            Context context = null;
            Context context2 = null;
            Context context3 = null;
            final DataCenter dataCenter = null;
            Context context4 = null;
            Room room = null;
            Context context5 = null;
            Context context6 = null;
            Room room2 = null;
            Room room3 = null;
            Context context7 = null;
            Context context8 = null;
            Room room4 = null;
            if (Intrinsics.areEqual(cls, ParticipateHourRankSettingItem.class)) {
                Context context9 = this.LIZLLL;
                if (context9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context2 = context9;
                }
                objNewInstance = new ParticipateHourRankSettingItem(context2);
            } else if (Intrinsics.areEqual(cls, ViewOnClickListenerC1352705Ba.class)) {
                Context context10 = this.LIZLLL;
                if (context10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context3 = context10;
                }
                objNewInstance = new ViewOnClickListenerC1352705Ba(context3);
            } else if (Intrinsics.areEqual(cls, C1774206qP.class)) {
                objNewInstance = new C1774206qP();
            } else if (Intrinsics.areEqual(cls, C07RC.class)) {
                DataCenter dataCenter2 = this.LIZJ;
                if (dataCenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                } else {
                    dataCenter = dataCenter2;
                }
                final InterfaceC1950507dk interfaceC1950507dk = this.LIZ;
                objNewInstance = new C18495076c(dataCenter, interfaceC1950507dk) { // from class: X.07RC
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(interfaceC1950507dk, "ability");
                        String value = ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().getValue();
                        super("选择清晰度", value == null ? "" : value, false, 12);
                        this.n = new ACListenerS16S0200000_2(dataCenter, interfaceC1950507dk, 125);
                    }
                };
            } else if (Intrinsics.areEqual(cls, RecordReplayHighlightsSetting.class)) {
                Context context11 = this.LIZLLL;
                if (context11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context4 = context11;
                }
                InterfaceC1950507dk interfaceC1950507dk2 = this.LIZ;
                ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 253);
                ALambdaS834S0100000_3 aLambdaS834S0100000_32 = new ALambdaS834S0100000_3(this, 254);
                if (this.LJ == LiveMode.MEDIA) {
                    z = true;
                } else {
                    z = false;
                }
                objNewInstance = new RecordReplayHighlightsSetting(context4, interfaceC1950507dk2, false, aLambdaS834S0100000_3, aLambdaS834S0100000_32, true, z);
            } else if (Intrinsics.areEqual(cls, C1418705aA.class)) {
                objNewInstance = new C1418705aA(this.LIZ, new ALambdaS834S0100000_3(this, 255), new ALambdaS834S0100000_3(this, 256));
            } else if (Intrinsics.areEqual(cls, C1954407eN.class)) {
                Room room5 = this.LIZIZ;
                if (room5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                } else {
                    room = room5;
                }
                objNewInstance = new C1954407eN(room, this.LIZ);
            } else if (Intrinsics.areEqual(cls, C07RJ.class)) {
                Context context12 = this.LIZLLL;
                if (context12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context5 = context12;
                }
                objNewInstance = new C07RJ(context5, this.LIZ);
            } else if (Intrinsics.areEqual(cls, LiveRealTimePlaybackSettingItem.class)) {
                Context context13 = this.LIZLLL;
                if (context13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context6 = context13;
                }
                InterfaceC1950507dk interfaceC1950507dk3 = this.LIZ;
                Boolean boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                objNewInstance = new LiveRealTimePlaybackSettingItem(context6, interfaceC1950507dk3, boolLIZ.booleanValue(), true);
            } else if (Intrinsics.areEqual(cls, ECReplaySettingItem.class)) {
                Context context14 = this.LIZLLL;
                if (context14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context14 = null;
                }
                InterfaceC1950507dk interfaceC1950507dk4 = this.LIZ;
                ALambdaS834S0100000_3 aLambdaS834S0100000_33 = new ALambdaS834S0100000_3(this, 257);
                LiveMode liveMode = this.LJ;
                Room room6 = this.LIZIZ;
                if (room6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                } else {
                    room2 = room6;
                }
                String anchorId = room2.getAnchorId();
                if (anchorId == null) {
                    anchorId = "";
                }
                objNewInstance = new ECReplaySettingItem(context14, interfaceC1950507dk4, aLambdaS834S0100000_33, true, liveMode, anchorId);
            } else if (Intrinsics.areEqual(cls, C05BZ.class)) {
                final InterfaceC1950507dk interfaceC1950507dk5 = this.LIZ;
                objNewInstance = new C18495076c(interfaceC1950507dk5) { // from class: X.05BZ
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(interfaceC1950507dk5, "ability");
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a01e);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        super(strLJJIII, null, false, 14);
                        this.n = new ACListenerS40S0100000_2(interfaceC1950507dk5, 626);
                    }
                };
            } else if (Intrinsics.areEqual(cls, C07RQ.class)) {
                Room room7 = this.LIZIZ;
                if (room7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                } else {
                    room3 = room7;
                }
                objNewInstance = new C07RQ(room3, this.LIZ);
            } else if (Intrinsics.areEqual(cls, SyncCommerceExplainingToProductDetailPage.class)) {
                Context context15 = this.LIZLLL;
                if (context15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context7 = context15;
                }
                objNewInstance = new SyncCommerceExplainingToProductDetailPage(context7, false, this.LIZ);
            } else if (Intrinsics.areEqual(cls, AllowAudienceRequestExplainingProducts.class)) {
                Context context16 = this.LIZLLL;
                if (context16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context8 = context16;
                }
                objNewInstance = new AllowAudienceRequestExplainingProducts(context8, this.LIZ);
            } else if (Intrinsics.areEqual(cls, C1950407dj.class)) {
                Room room8 = this.LIZIZ;
                if (room8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                } else {
                    room4 = room8;
                }
                objNewInstance = new C1950407dj(room4, this.LIZ);
            } else if (Intrinsics.areEqual(cls, ViewOnClickListenerC1352805Bb.class)) {
                Room room9 = this.LIZIZ;
                if (room9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room9 = null;
                }
                Context context17 = this.LIZLLL;
                if (context17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context17;
                }
                objNewInstance = new ViewOnClickListenerC1352805Bb(room9, context);
            } else {
                objNewInstance = cls.newInstance();
            }
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "createInstance(...)");
            ((ArrayList) list).add(objNewInstance);
        }
    }
}

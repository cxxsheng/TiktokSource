package X;

import android.content.Context;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1582200rAN implements InterfaceC1582240rAR, InterfaceC1582530rAu, InterfaceC1582330rAa, InterfaceC1582320rAZ, InterfaceC1582370rAe, InterfaceC1582390rAg, InterfaceC1582520rAt, InterfaceC1582380rAf, InterfaceC1582340rAb {
    public final /* synthetic */ InterfaceC1582240rAR LIZ;
    public final /* synthetic */ InterfaceC1582530rAu LIZIZ;
    public final /* synthetic */ InterfaceC1582330rAa LIZJ;
    public final /* synthetic */ InterfaceC1582320rAZ LIZLLL;
    public final /* synthetic */ InterfaceC1582370rAe LJ;
    public final /* synthetic */ InterfaceC1582390rAg LJFF;
    public final /* synthetic */ InterfaceC1582520rAt LJI;
    public final /* synthetic */ InterfaceC1582380rAf LJII;
    public final /* synthetic */ InterfaceC1582340rAb LJIIIIZZ;
    public EditText LJIIIZ;
    public long LJIIJ;
    public C1618310s6c LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;

    @Override // X.InterfaceC1582330rAa
    public final void LIZ(EditText editText) {
        this.LIZJ.LIZ(editText);
    }

    public void LIZIZ(BaseEmoji baseEmoji, String str, EditText editText) {
        this.LIZJ.LIZIZ(baseEmoji, str, editText);
    }

    @Override // X.InterfaceC1582240rAR
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1582520rAt
    public final void LIZLLL(boolean z) {
        this.LJI.LIZLLL(z);
    }

    @Override // X.InterfaceC1582240rAR
    public final int LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1582240rAR
    public final void LJFF(FusionEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        this.LIZ.LJFF(emoji);
    }

    @Override // X.InterfaceC1582370rAe
    public final boolean LJI() {
        return this.LJ.LJI();
    }

    @Override // X.InterfaceC1582390rAg
    public final int LJII() {
        return this.LJFF.LJII();
    }

    @Override // X.InterfaceC1582340rAb
    public final void LJIIIIZZ(C1582960rBb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIIZZ.LJIIIIZZ(listener);
    }

    @Override // X.InterfaceC1582530rAu
    public final void LJIIIZ(boolean z) {
        this.LIZIZ.LJIIIZ(z);
    }

    @Override // X.InterfaceC1582240rAR
    public final void LJIIJ(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        this.LIZ.LJIIJ(watcher);
    }

    @Override // X.InterfaceC1582240rAR
    public final void LJIIJJI(ITabItem tabItem) {
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        this.LIZ.LJIIJJI(tabItem);
    }

    @Override // X.InterfaceC1582240rAR
    public final void LJIIL(IActivityEmoji activityEmoji) {
        Intrinsics.checkNotNullParameter(activityEmoji, "activityEmoji");
        this.LIZ.LJIIL(activityEmoji);
    }

    @Override // X.InterfaceC1582240rAR
    public final int[] LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // X.InterfaceC1582380rAf
    public final void LJIILJJIL(int i) {
        this.LJII.LJIILJJIL(i);
    }

    @Override // X.InterfaceC1582320rAZ
    public final void LJIILL(InterfaceC1582060rA9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.LJIILL(listener);
    }

    @Override // X.InterfaceC1582380rAf
    public final boolean LJIILLIIL() {
        return this.LJII.LJIILLIIL();
    }

    @Override // X.InterfaceC1582370rAe
    public final int LJIIZILJ() {
        return this.LJ.LJIIZILJ();
    }

    @Override // X.InterfaceC1582320rAZ
    public final void LJIJ() {
        this.LIZLLL.LJIJ();
    }

    @Override // X.InterfaceC1582240rAR
    public final void LJIJI(FusionEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        this.LIZ.LJIJI(emoji);
    }

    @Override // X.InterfaceC1582240rAR
    public final long LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // X.InterfaceC1582390rAg
    public final long LJIJJLI() {
        return this.LJFF.LJIJJLI();
    }

    @Override // X.InterfaceC1582320rAZ
    public final int LJIL() {
        return this.LIZLLL.LJIL();
    }

    @Override // X.InterfaceC1582340rAb
    public final int LJJ() {
        return this.LJIIIIZZ.LJJ();
    }

    public void LJJI(InputDialogFragmentSwitchType switchType, AbsLiveInputSecondaryFragment fragment) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public boolean LJJIFFI() {
        return false;
    }

    public abstract void LJJII();

    public abstract void LJJIII();

    public abstract void LJJIIJ();

    public abstract void LJJIIJZLJL();

    public void LJJIIZ(boolean z) {
    }

    public void LJJIIZI(boolean z) {
    }

    public abstract void LJJIJ(boolean z);

    public void LJJIJIIJI(boolean z) {
    }

    public abstract FragmentActivity LJJIJIIJIL();

    public abstract InputSectionType LJJIJIL();

    public abstract Context LJJIJL();

    public abstract DataCenter LJJIJLIJ();

    public abstract CommentFlowContext LJJIL();

    public abstract Fragment LJJIZ();

    public InterfaceC1575990r0M LJJJ() {
        return null;
    }

    public abstract C1575450qzU LJJJI();

    public abstract int LJJJIL();

    public abstract int LJJJJ();

    public abstract MeasureLinearLayout LJJJJJ();

    public abstract IBaseUser LJJJJJL();

    public abstract boolean LJJJLZIJ();

    public abstract boolean LJJJZ();

    public abstract boolean LJJL();

    public abstract boolean LJJLI();

    public void LJJLIIIIJ(InputDialogFragmentSwitchType switchType, AbsLiveInputSecondaryFragment fragment) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public abstract void LJJLIIIJ(ITabItem iTabItem);

    public abstract void LJJLIIIJILLIZJL();

    public abstract void LJJLIIIJJI(InterfaceC1582660rB7 interfaceC1582660rB7);

    public abstract void LJJLIIIJJIZ(TokenCert tokenCert);

    public void LJJLIIIJL(long j, String str) {
    }

    public abstract void LJJLIIIJLJLI();

    public abstract void LJJLIIIJLLLLLLLZ(int i);

    public abstract void LJJLIIJ();

    public void LJJLIL() {
    }

    public void LJJLJ() {
    }

    public abstract void LJJLJLI();

    public abstract void LJJLL();

    public void LJJZ() {
    }

    public abstract void LJJZZI();

    public abstract void LJJZZIII();

    public abstract void LJL();

    @Override // X.InterfaceC1582240rAR
    public final void stopLoading() {
        this.LIZ.stopLoading();
    }

    public final InterfaceC1575530qzc LJJJJI() {
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(LJJIJLIJ(), null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null) {
            return interfaceC1702406epDr.getValue();
        }
        return null;
    }

    public final long LJJJJIZL() {
        IRoom iRoomMiddlewareRoom;
        DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
        if (dataCenterLJJIJLIJ != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenterLJJIJLIJ)) != null) {
            return iRoomMiddlewareRoom.getRoomId();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJJJL() {
        CommentInputConfig.State state;
        C1575450qzU c1575450qzULJJJI;
        CommentInputConfig commentInputConfig;
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LIZLLL;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            return true;
        }
        if (state != CommentInputConfig.State.ForeClose && (c1575450qzULJJJI = LJJJI()) != null && c1575450qzULJJJI.LIZIZ) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null || num.intValue() != 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJJJLI() {
        CommentInputConfig.State state;
        CommentInputConfig commentInputConfig;
        if (Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.081x
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue(), Boolean.FALSE)) {
            return false;
        }
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LJIJJ;
        } else {
            state = null;
        }
        if (state != CommentInputConfig.State.ForceOpen && state == CommentInputConfig.State.ForeClose) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJJJLL() {
        CommentInputConfig.State state;
        C1575450qzU c1575450qzULJJJI;
        CommentInputConfig commentInputConfig;
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LIZJ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            return true;
        }
        if (state != CommentInputConfig.State.ForeClose && (c1575450qzULJJJI = LJJJI()) != null && c1575450qzULJJJI.LIZ) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null || num.intValue() != 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJJJZ() {
        CommentInputConfig.State state;
        C1575450qzU c1575450qzULJJJI;
        CommentInputConfig commentInputConfig;
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LIZ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            return true;
        }
        if (state == CommentInputConfig.State.ForeClose || (c1575450qzULJJJI = LJJJI()) == null) {
            return false;
        }
        return c1575450qzULJJJI.LIZJ;
    }

    public final boolean LJJJLL() {
        CommentInputConfig.State state;
        C1575450qzU c1575450qzULJJJI;
        CommentInputConfig commentInputConfig;
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LJ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            return true;
        }
        if (state == CommentInputConfig.State.ForeClose || (c1575450qzULJJJI = LJJJI()) == null) {
            return false;
        }
        return c1575450qzULJJJI.LJ;
    }

    public final boolean LJJJLIIL() {
        CommentInputConfig.State state;
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        CommentInputConfig commentInputConfig;
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LJIIJ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            return true;
        }
        if (state == CommentInputConfig.State.ForeClose || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(LJJIJLIJ(), 0L)) == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null || (roomAuthStatus = value.getRoomAuthStatus()) == null) {
            return false;
        }
        return roomAuthStatus.isEnableInteractivtyShare();
    }

    public final boolean LJJJJZI() {
        Boolean boolValueOf;
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        boolean zAreEqual;
        boolean z;
        boolean zAreEqual2;
        InterfaceC1702406ep<Boolean> interfaceC1702406epDZ;
        CommentInputConfig commentInputConfig;
        CommentFlowContext commentFlowContextLJJIL = LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            boolValueOf = Boolean.valueOf(commentInputConfig.LJIJJLI);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(boolValueOf, bool) || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(LJJIJLIJ(), 0L)) == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
        if (dataCenterLJJIJLIJ != null) {
            zAreEqual = Intrinsics.areEqual(dataCenterLJJIJLIJ.get("data_is_anchor", (String) bool), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Boolean bool2 = C279850ArE.LIZ;
        IRoomAuthStatus roomAuthStatus = value.getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.isEnablePinHighlight()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        if (interfaceC1583400rCJLJ != null && (interfaceC1702406epDZ = interfaceC1583400rCJLJ.dZ()) != null) {
            zAreEqual2 = Intrinsics.areEqual(interfaceC1702406epDZ.getValue(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        if (!z || !zAreEqual2 || !C279850ArE.LIZ.booleanValue() || zAreEqual) {
            return false;
        }
        return true;
    }

    public AbstractC1582200rAN(C1581960r9z c1581960r9z, C1582850rBQ c1582850rBQ, C1582750rBG emojiSectionBridge, C1582040rA7 danmakuSectionBridge, C1584200rDb c1584200rDb, C1582470rAo c1582470rAo, C1582790rBK c1582790rBK, C1582550rAw c1582550rAw, C1582930rBY c1582930rBY, C1582250rAS c1582250rAS, int i) {
        InterfaceC1582240rAR contentSectionBridge = c1581960r9z;
        contentSectionBridge = (i & 1) != 0 ? ContentSectionProvider.LJI : contentSectionBridge;
        InterfaceC1582530rAu landscapeControlSectionBridge = c1582850rBQ;
        landscapeControlSectionBridge = (i & 2) != 0 ? C1582760rBH.LJ : landscapeControlSectionBridge;
        InterfaceC1582370rAe audioComposeBridge = c1584200rDb;
        audioComposeBridge = (i & 16) != 0 ? C1584190rDa.LJIJJLI : audioComposeBridge;
        InterfaceC1582520rAt inputSendSectionBridge = c1582470rAo;
        inputSendSectionBridge = (i & 32) != 0 ? C1582450rAm.LIZLLL : inputSendSectionBridge;
        InterfaceC1582380rAf newPortraitControlSectionBridge = c1582790rBK;
        newPortraitControlSectionBridge = (i & 64) != 0 ? C1582730rBE.LJ : newPortraitControlSectionBridge;
        Object audioSectionBridge = c1582550rAw;
        audioSectionBridge = (i & 128) != 0 ? C1584180rDZ.LJFF : audioSectionBridge;
        InterfaceC1582390rAg wordAssociateBridge = c1582930rBY;
        wordAssociateBridge = (i & 256) != 0 ? C1582920rBX.LIZLLL : wordAssociateBridge;
        InterfaceC1582340rAb mentionBridge = c1582250rAS;
        mentionBridge = (i & 512) != 0 ? C1582230rAQ.LIZLLL : mentionBridge;
        Intrinsics.checkNotNullParameter(contentSectionBridge, "contentSectionBridge");
        Intrinsics.checkNotNullParameter(landscapeControlSectionBridge, "landscapeControlSectionBridge");
        Intrinsics.checkNotNullParameter(emojiSectionBridge, "emojiSectionBridge");
        Intrinsics.checkNotNullParameter(danmakuSectionBridge, "danmakuSectionBridge");
        Intrinsics.checkNotNullParameter(audioComposeBridge, "audioComposeBridge");
        Intrinsics.checkNotNullParameter(inputSendSectionBridge, "inputSendSectionBridge");
        Intrinsics.checkNotNullParameter(newPortraitControlSectionBridge, "newPortraitControlSectionBridge");
        Intrinsics.checkNotNullParameter(audioSectionBridge, "audioSectionBridge");
        Intrinsics.checkNotNullParameter(wordAssociateBridge, "wordAssociateBridge");
        Intrinsics.checkNotNullParameter(mentionBridge, "mentionBridge");
        this.LIZ = contentSectionBridge;
        this.LIZIZ = landscapeControlSectionBridge;
        this.LIZJ = emojiSectionBridge;
        this.LIZLLL = danmakuSectionBridge;
        this.LJ = audioComposeBridge;
        this.LJFF = wordAssociateBridge;
        this.LJI = inputSendSectionBridge;
        this.LJII = newPortraitControlSectionBridge;
        this.LJIIIIZZ = mentionBridge;
    }
}

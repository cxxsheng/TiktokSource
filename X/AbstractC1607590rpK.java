package X;

import android.content.Context;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1607590rpK implements InterfaceC1607660rpR, InterfaceC1607680rpT, InterfaceC1607670rpS, InterfaceC1607700rpV, InterfaceC1607690rpU {
    public final /* synthetic */ InterfaceC1607660rpR LIZ;
    public final /* synthetic */ InterfaceC1607680rpT LIZIZ;
    public final /* synthetic */ InterfaceC1607670rpS LIZJ;
    public final /* synthetic */ InterfaceC1607700rpV LIZLLL;
    public final /* synthetic */ InterfaceC1607690rpU LJ;
    public EditText LJFF;

    @Override // X.InterfaceC1607670rpS
    public final void LIZ(EditText editText) {
        this.LIZJ.LIZ(editText);
    }

    @Override // X.InterfaceC1607670rpS
    public final void LIZIZ(BaseEmoji baseEmoji, String str, EditText editText) {
        this.LIZJ.LIZIZ(baseEmoji, str, editText);
    }

    @Override // X.InterfaceC1607660rpR
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1607680rpT
    public final void LIZLLL(boolean z) {
        this.LIZIZ.LIZLLL(z);
    }

    @Override // X.InterfaceC1607660rpR
    public final int LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1607660rpR
    public final void LJFF(SkinSelection skinSelection) {
        this.LIZ.LJFF(skinSelection);
    }

    @Override // X.InterfaceC1607700rpV
    public final void LJI() {
        this.LIZLLL.LJI();
    }

    @Override // X.InterfaceC1607690rpU
    public final void LJII(VSInputSectionType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.LJ.LJII(panelType);
    }

    @Override // X.InterfaceC1607680rpT
    public final void LJIIIIZZ(SkinSelection skinSelection) {
        this.LIZIZ.LJIIIIZZ(skinSelection);
    }

    @Override // X.InterfaceC1607690rpU
    public final void LJIIIZ(SkinSelection skinSelection) {
        this.LJ.LJIIIZ(skinSelection);
    }

    @Override // X.InterfaceC1607680rpT
    public final void LJIIJ() {
        this.LIZIZ.LJIIJ();
    }

    public abstract void LJIIL();

    public abstract FragmentActivity LJIILIIL();

    public abstract VSInputSectionType LJIILJJIL();

    public abstract Context LJIILL();

    public abstract DataCenter LJIILLIIL();

    public abstract VSInputPanelAttrs LJIIZILJ();

    public abstract int LJIJ();

    public abstract boolean LJIJI();

    public abstract void LJIJJ();

    public abstract void LJIJJLI(boolean z);

    public abstract void LJIL();

    public abstract void LJJ(C1607420rp3 c1607420rp3);

    public abstract void LJJI();

    public abstract void LJJIFFI();

    public abstract void LJJII();

    public abstract void LJJIII(String str);

    public abstract void LJJIIJ(String str);

    @Override // X.InterfaceC1607700rpV
    public final void LJJIIJZLJL(boolean z) {
        this.LIZLLL.LJJIIJZLJL(z);
    }

    @Override // X.InterfaceC1607700rpV
    public final void LJJIJLIJ(boolean z) {
        this.LIZLLL.LJJIJLIJ(z);
    }

    public final Map<String, String> LJIIJJI() {
        String msgBoardShowType;
        String tabName;
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        InterfaceC1607800rpf interfaceC1607800rpfLJJI;
        IRoom room;
        IEpisodeExtraInfo episodeExtra;
        Long id;
        String string;
        Map<String, String> map;
        Map<String, String> map2;
        Episode episode;
        String str;
        Map<String, String> mapLIZLLL;
        Map<String, String> mapLIZLLL2;
        ReplayDataContext replayDataContextLJFF;
        ReplayDataContext replayDataContextLJFF2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ = LJIIZILJ();
        String str2 = "";
        if (vSInputPanelAttrsLJIIZILJ == null || (msgBoardShowType = vSInputPanelAttrsLJIIZILJ.getMsgBoardShowType()) == null) {
            msgBoardShowType = "";
        }
        linkedHashMap.put("show_type", msgBoardShowType);
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2 = LJIIZILJ();
        if (vSInputPanelAttrsLJIIZILJ2 == null || (tabName = vSInputPanelAttrsLJIIZILJ2.getTabName()) == null) {
            tabName = "";
        }
        linkedHashMap.put("tab_name", tabName);
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        InterfaceC1702406ep<Object> interfaceC1702406epSl12 = null;
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF2 = interfaceC1753706n6LIZJ.LJFF(null)) != null) {
            interfaceC1702406epSl1 = replayDataContextLJFF2.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if (!(interfaceC1702406epSl1 instanceof InterfaceC1702406ep) || interfaceC1702406epSl1 == null || (interfaceC1607800rpfLJJI = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) == null) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(LJIILLIIL(), null);
            if (c07jvLJIJI != null) {
                interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
            } else {
                interfaceC1607800rpfLJJI = null;
            }
            if (!(interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf)) {
                interfaceC1607800rpfLJJI = null;
            }
        }
        InterfaceC1753706n6 interfaceC1753706n6LIZJ2 = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ2 != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ2.LJFF(null)) != null) {
            interfaceC1702406epSl12 = replayDataContextLJFF.sl1();
        }
        if (interfaceC1702406epSl12 != null) {
            DataCenter dataCenterLJIILLIIL = LJIILLIIL();
            if (dataCenterLJIILLIIL != null) {
                InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                if (interfaceC1894107NgLJFF != null && (mapLIZLLL2 = interfaceC1894107NgLJFF.LIZLLL(dataCenterLJIILLIIL, ReplayEpisodeLog.class)) != null) {
                    for (Map.Entry<String, String> entry : mapLIZLLL2.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
                if (interfaceC1894107NgLJFF2 != null && (mapLIZLLL = interfaceC1894107NgLJFF2.LIZLLL(dataCenterLJIILLIIL, C18354070r.class)) != null) {
                    for (Map.Entry<String, String> entry2 : mapLIZLLL.entrySet()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            linkedHashMap.put("is_replay", ProfileManager.VERSION);
            linkedHashMap.put("from_content_type", "replay");
            if (interfaceC1607800rpfLJJI != null && (episode = interfaceC1607800rpfLJJI.getEpisode()) != null && (str = episode.idStr) != null) {
                str2 = str;
            }
            linkedHashMap.put("vs_from_episode_id", str2);
            return linkedHashMap;
        }
        ILiveLogFilter iLiveLogFilterLJIILIIL = AnonymousClass0701.LJIIJJI().LJIILIIL(C274780Aj3.class);
        if ((iLiveLogFilterLJIILIIL instanceof ILiveLogFilter) && iLiveLogFilterLJIILIIL != null && (map2 = iLiveLogFilterLJIILIIL.getMap()) != null) {
            linkedHashMap.putAll(map2);
        }
        ILiveLogFilter iLiveLogFilterLJIILIIL2 = AnonymousClass0701.LJIIJJI().LJIILIIL(IRoom.class);
        if ((iLiveLogFilterLJIILIIL2 instanceof ILiveLogFilter) && iLiveLogFilterLJIILIIL2 != null && (map = iLiveLogFilterLJIILIIL2.getMap()) != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("is_replay", "0");
        linkedHashMap.put("from_content_type", "live");
        if (interfaceC1607800rpfLJJI != null && (room = interfaceC1607800rpfLJJI.getRoom()) != null && (episodeExtra = room.getEpisodeExtra()) != null && (id = episodeExtra.getId()) != null && (string = id.toString()) != null) {
            str2 = string;
        }
        linkedHashMap.put("vs_from_episode_id", str2);
        return linkedHashMap;
    }

    public AbstractC1607590rpK(InterfaceC1607660rpR contentSectionBridge, InterfaceC1607670rpS emojiSectionBridge, InterfaceC1607680rpT portraitControlSectionBridge, InterfaceC1607700rpV skinSectionBridge, InterfaceC1607690rpU bottomTipSectionBridge) {
        Intrinsics.checkNotNullParameter(contentSectionBridge, "contentSectionBridge");
        Intrinsics.checkNotNullParameter(emojiSectionBridge, "emojiSectionBridge");
        Intrinsics.checkNotNullParameter(portraitControlSectionBridge, "portraitControlSectionBridge");
        Intrinsics.checkNotNullParameter(skinSectionBridge, "skinSectionBridge");
        Intrinsics.checkNotNullParameter(bottomTipSectionBridge, "bottomTipSectionBridge");
        this.LIZ = contentSectionBridge;
        this.LIZIZ = portraitControlSectionBridge;
        this.LIZJ = emojiSectionBridge;
        this.LIZLLL = skinSectionBridge;
        this.LJ = bottomTipSectionBridge;
    }
}

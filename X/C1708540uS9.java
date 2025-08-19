package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0uS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708540uS9 implements InterfaceC581000Mjn {
    public final SessionInfo a;
    public final Fragment b;
    public final AdapterController<Message> c;
    public final MutableLiveData<Set<Message>> d;
    public final MutableLiveData e;
    public RecyclerView f;
    public final Map<String, C580770MjQ> g;
    public ChatRoomState h;

    @Override // X.InterfaceC581000Mjn
    public final LiveData<Set<Message>> getSelectedData() {
        return this.e;
    }

    public final void LIZ() {
        this.d.setValue(new LinkedHashSet());
        ((LinkedHashMap) this.g).clear();
    }

    public final void LIZIZ() {
        List<Message> selectMsgList = this.a.getSelectMsgList();
        if (selectMsgList != null && (!selectMsgList.isEmpty())) {
            Set<Message> value = this.d.getValue();
            if (value == null) {
                value = new LinkedHashSet<>();
            }
            value.addAll(selectMsgList);
            this.d.setValue(value);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C970400bFb eventInit) {
        Intrinsics.checkNotNullParameter(eventInit, "eventInit");
        if (!this.a.isSameConversation(eventInit.LIZ)) {
            return;
        }
        Set<Message> value = this.d.getValue();
        if (value == null) {
            value = new LinkedHashSet<>();
        }
        List listLIZJ = C1501300p3t.LIZJ(this.a.getConversationId());
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            value.addAll(listLIZJ);
            this.d.setValue(value);
            AdapterController<Message> adapterController = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1708540uS9.class.getSimpleName());
            sb.append("_InitSelectedMsgChangeEvent");
            adapterController.LIZ(StringBuilderCache.release(sb), -1, null);
        }
    }

    @Override // X.InterfaceC581000Mjn
    public final void handleMsgSelected(boolean z, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Set<Message> value = this.d.getValue();
        if (value == null) {
            value = new LinkedHashSet<>();
        }
        boolean zContains = value.contains(msg);
        if (z) {
            if (!zContains) {
                value.add(msg);
                this.d.setValue(value);
            }
        } else if (zContains) {
            value.remove(msg);
            this.d.setValue(value);
        }
        try {
            LIZJ(msg, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.rep1.mul98", "hmssel1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    public final void LIZJ(Message message, boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C1710570uVQ c1710570uVQ;
        BasicViewHolder basicViewHolder;
        InterfaceC1709500uTh interfaceC1709500uThLJJIJIL;
        if (this.h != ChatRoomState.REPORT) {
            if (z) {
                if (!this.g.containsKey(message.getUuid())) {
                    AdapterController<Message> adapterController = this.c;
                    int iSwitchPositionInAdapter = adapterController.switchPositionInAdapter(adapterController.LJIJJ(message, AdapterController.TypeEnum.IN_ADAPTER));
                    RecyclerView recyclerView = this.f;
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iSwitchPositionInAdapter);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1710570uVQ) {
                        c1710570uVQ = (C1710570uVQ) viewHolderFindViewHolderForAdapterPosition;
                    } else {
                        c1710570uVQ = null;
                    }
                    if (c1710570uVQ != null) {
                        boolean zLJIIL = false;
                        if (c1710570uVQ.d) {
                            CellInteract cellInteract = c1710570uVQ.f3699t;
                            if (cellInteract != null && (interfaceC1709500uThLJJIJIL = cellInteract.LJJIJIL()) != null) {
                                zLJIIL = interfaceC1709500uThLJJIJIL.LJIIL();
                            }
                            Map<String, C580770MjQ> map = this.g;
                            String uuid = message.getUuid();
                            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                            map.put(uuid, new C580770MjQ(zLJIIL));
                            return;
                        }
                        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = c1710570uVQ.c;
                        if ((abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) != null) {
                            if (basicViewHolder instanceof C577440Me3) {
                                InterfaceC1709500uTh interfaceC1709500uTh = ((C577440Me3) basicViewHolder).N4.S;
                                if (interfaceC1709500uTh != null) {
                                    zLJIIL = interfaceC1709500uTh.LJIIL();
                                }
                            } else {
                                InterfaceC1709500uTh interfaceC1709500uTh2 = basicViewHolder.S;
                                if (interfaceC1709500uTh2 != null) {
                                    zLJIIL = interfaceC1709500uTh2.LJIIL();
                                }
                            }
                            Map<String, C580770MjQ> map2 = this.g;
                            String uuid2 = message.getUuid();
                            Intrinsics.checkNotNullExpressionValue(uuid2, "getUuid(...)");
                            map2.put(uuid2, new C580770MjQ(zLJIIL));
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleItemSelected ");
                        sb.append(iSwitchPositionInAdapter);
                        sb.append(' ');
                        sb.append(message.getUuid());
                        sb.append(" no get viewholder");
                        IMLog.i(StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleItemSelected for cell ");
                    sb2.append(iSwitchPositionInAdapter);
                    sb2.append(' ');
                    sb2.append(message.getUuid());
                    sb2.append(" no get viewholder");
                    IMLog.i(StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            this.g.remove(message.getUuid());
        }
    }

    public C1708540uS9(SessionInfo sessionInfo, Fragment fragment, CellAdapterController mAdapterController) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mAdapterController, "mAdapterController");
        this.a = sessionInfo;
        this.b = fragment;
        this.c = mAdapterController;
        MutableLiveData<Set<Message>> mutableLiveData = new MutableLiveData<>(new LinkedHashSet());
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        this.g = new LinkedHashMap();
    }
}

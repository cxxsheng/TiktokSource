package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ABIMInteractivePlayOptSetting;
import com.ss.android.ugc.aweme.im.abtest.InteractiveEmojiDelayTimeSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.IndexType;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.ResourceTriggerType;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0usv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1725140usv {
    public final SessionInfo LIZ;
    public final List<InterfaceC1725130usu> LIZIZ;
    public final MutableLiveData<InterfaceC1725230ut4> LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public final CopyOnWriteArrayList<InterfaceC1725230ut4> LJ;
    public boolean LJFF;
    public boolean LJI;
    public volatile boolean LJII;
    public InterfaceC1725340utF<?> LJIIIIZZ;
    public InterfaceC1725230ut4 LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;

    public long LIZJ() {
        return this.LJIIJJI;
    }

    public void LJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1711700uXF.LIZJ(this.LIZ.getConversationId(), IndexType.CHECKED_INDEX, message.getOrderIndex());
    }

    public final void LIZLLL(InterfaceC1725230ut4 playSource) {
        InterfaceC1725230ut4 interfaceC1725230ut4;
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        if (this.LJII && playSource.LIZJ() != PlaySourceRacePolicy.SEIZE) {
            if (playSource.LIZJ() == PlaySourceRacePolicy.InQueue) {
                this.LJ.add(playSource);
                MutableLiveData<Boolean> mutableLiveData = this.LIZLLL;
                if (mutableLiveData != null) {
                    mutableLiveData.postValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (!this.LJII || (((interfaceC1725230ut4 = this.LJIIIZ) != null && interfaceC1725230ut4.LJ(playSource)) || playSource.LIZJ() != PlaySourceRacePolicy.MERGE_SEIZE)) {
                if (playSource.LIZJ() != PlaySourceRacePolicy.InQueue_SEIZE) {
                    return;
                }
                this.LJ.add(0, playSource);
                MutableLiveData<Boolean> mutableLiveData2 = this.LIZLLL;
                if (mutableLiveData2 == null) {
                    return;
                }
                mutableLiveData2.postValue(Boolean.TRUE);
                return;
            }
            this.LIZJ.postValue(playSource);
            MutableLiveData<Boolean> mutableLiveData3 = this.LIZLLL;
            if (mutableLiveData3 == null) {
                return;
            }
            mutableLiveData3.postValue(Boolean.TRUE);
            return;
        }
        this.LIZJ.postValue(playSource);
        MutableLiveData<Boolean> mutableLiveData4 = this.LIZLLL;
        if (mutableLiveData4 == null) {
            return;
        }
        mutableLiveData4.postValue(Boolean.TRUE);
    }

    public final void LIZIZ(List<Message> list) {
        long jLIZ = C1711700uXF.LIZ(this.LIZ.getConversationId(), IndexType.CHECKED_INDEX);
        for (Message message : list) {
            if (C1725170usy.LIZ(message)) {
                Boolean boolLIZ = LIZ(list, message, true);
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolLIZ, bool)) {
                    MutableLiveData<Boolean> mutableLiveData = this.LIZLLL;
                    if (mutableLiveData != null) {
                        mutableLiveData.postValue(bool);
                        return;
                    }
                    return;
                }
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            if (((Message) obj).getOrderIndex() > jLIZ) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            MutableLiveData<Boolean> mutableLiveData2 = this.LIZLLL;
            if (mutableLiveData2 != null) {
                mutableLiveData2.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Boolean boolLIZ2 = LIZ(list, (Message) it.next(), true);
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZ2, bool2)) {
                MutableLiveData<Boolean> mutableLiveData3 = this.LIZLLL;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.postValue(bool2);
                    return;
                }
                return;
            }
        }
        MutableLiveData<Boolean> mutableLiveData4 = this.LIZLLL;
        if (mutableLiveData4 == null) {
            return;
        }
        mutableLiveData4.postValue(Boolean.FALSE);
    }

    public final Boolean LIZ(List messageList, Message message, boolean z) {
        boolean z2;
        InterfaceC1725230ut4 interfaceC1725230ut4;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        int iIndexOf = messageList.indexOf(message);
        if (iIndexOf == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        KProperty<Object>[] kPropertyArr = C1736080vAZ.LIZ;
        C1736630vBS c1736630vBS = C1736080vAZ.LIZIZ;
        KProperty<Object>[] kPropertyArr2 = C1736080vAZ.LIZ;
        KProperty<Object> property = kPropertyArr2[0];
        c1736630vBS.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        c1736630vBS.a = z2;
        boolean zIsSelf = message.isSelf();
        C1736620vBR c1736620vBR = C1736080vAZ.LIZJ;
        KProperty<Object> property2 = kPropertyArr2[1];
        c1736620vBR.getClass();
        Intrinsics.checkNotNullParameter(property2, "property");
        c1736620vBR.a = zIsSelf;
        List listSubList = messageList.subList(iIndexOf, messageList.size());
        List<InterfaceC1725130usu> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC1725130usu) obj).LIZJ() == ResourceTriggerType.MESSAGE.getValue()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1725130usu interfaceC1725130usu = (InterfaceC1725130usu) it.next();
            InterfaceC1725230ut4 interfaceC1725230ut4LIZLLL = interfaceC1725130usu.LIZLLL(new C1725210ut2(listSubList, z));
            if (interfaceC1725230ut4LIZLLL != null) {
                if ((interfaceC1725230ut4LIZLLL instanceof C1725200ut1) && ((C1725200ut1) interfaceC1725230ut4LIZLLL).LIZJ) {
                    interfaceC1725130usu.LIZIZ(new ALambdaS610S0200000_34(this, interfaceC1725230ut4LIZLLL, 6), interfaceC1725230ut4LIZLLL);
                    return Boolean.TRUE;
                }
                PlaySourceRacePolicy playSourceRacePolicyLIZJ = interfaceC1725230ut4LIZLLL.LIZJ();
                if ((!listSubList.isEmpty()) && ((Message) CollectionsKt___CollectionsKt.first(listSubList)).isSelf() && playSourceRacePolicyLIZJ != PlaySourceRacePolicy.InQueue) {
                    if (((Boolean) ABIMInteractivePlayOptSetting.LIZ.getValue()).booleanValue() && this.LJIIIIZZ != null) {
                        IMLog.i("InteractiveLogic", "stop playing player");
                        EventBusWrapper.postUseMainThread(new Object() { // from class: X.0ut7
                        });
                    }
                    if (!ABImDiskOptimize.LIZIZ || interfaceC1725230ut4LIZLLL.LIZ()) {
                        this.LJ.clear();
                        this.LIZJ.postValue(interfaceC1725230ut4LIZLLL);
                    } else {
                        interfaceC1725130usu.LIZIZ(new ALambdaS610S0200000_34(this, interfaceC1725230ut4LIZLLL, 7), interfaceC1725230ut4LIZLLL);
                    }
                    return Boolean.TRUE;
                }
                if (this.LJII && playSourceRacePolicyLIZJ != PlaySourceRacePolicy.SEIZE) {
                    if (playSourceRacePolicyLIZJ == PlaySourceRacePolicy.InQueue) {
                        this.LJ.add(interfaceC1725230ut4LIZLLL);
                        return Boolean.TRUE;
                    }
                    if ((!this.LJII || (((interfaceC1725230ut4 = this.LJIIIZ) != null && interfaceC1725230ut4.LJ(interfaceC1725230ut4LIZLLL)) || playSourceRacePolicyLIZJ != PlaySourceRacePolicy.MERGE_SEIZE)) && !(this.LJIIIZ instanceof C1725280ut9)) {
                        return Boolean.FALSE;
                    }
                    if (!ABImDiskOptimize.LIZIZ || interfaceC1725230ut4LIZLLL.LIZ()) {
                        this.LIZJ.postValue(interfaceC1725230ut4LIZLLL);
                    } else {
                        interfaceC1725130usu.LIZIZ(new ALambdaS610S0200000_34(this, interfaceC1725230ut4LIZLLL, 9), interfaceC1725230ut4LIZLLL);
                    }
                    return Boolean.TRUE;
                }
                if (!ABImDiskOptimize.LIZIZ || interfaceC1725230ut4LIZLLL.LIZ()) {
                    this.LIZJ.postValue(interfaceC1725230ut4LIZLLL);
                } else {
                    interfaceC1725130usu.LIZIZ(new ALambdaS610S0200000_34(this, interfaceC1725230ut4LIZLLL, 8), interfaceC1725230ut4LIZLLL);
                }
                return Boolean.TRUE;
            }
        }
        return null;
    }

    public C1725140usv(SessionInfo mSessionInfo, List<InterfaceC1725130usu> mStrategyHandlers, MutableLiveData<InterfaceC1725230ut4> mPlayEvent, MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mSessionInfo, "mSessionInfo");
        Intrinsics.checkNotNullParameter(mStrategyHandlers, "mStrategyHandlers");
        Intrinsics.checkNotNullParameter(mPlayEvent, "mPlayEvent");
        this.LIZ = mSessionInfo;
        this.LIZIZ = mStrategyHandlers;
        this.LIZJ = mPlayEvent;
        this.LIZLLL = mutableLiveData;
        this.LJ = new CopyOnWriteArrayList<>();
        this.LJFF = true;
        Lazy lazy = InteractiveEmojiDelayTimeSettings.LIZ;
        this.LJIIJ = ((Number) lazy.getValue()).longValue();
        this.LJIIJJI = ((Number) lazy.getValue()).longValue();
    }
}

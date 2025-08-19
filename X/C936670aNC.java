package X;

import Y.AComparatorS59S0000000_5;
import Y.AObjectS160S0100000_22;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.backupsei.core.BackupSeiIndicator;
import com.bytedance.android.livesdk.message.model.BackupSeiMessage;
import com.bytedance.android.livesdk.message.model.BackupSeiModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aNC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936670aNC implements InterfaceC15814060z, InterfaceC936730aNI, InterfaceC936780aNN, InterfaceC936770aNM {
    public final IRoom LIZ;
    public final ILivePlayerClient LIZIZ;
    public final InterfaceC909130Zem LIZJ;
    public final InterfaceC909120Zel LIZLLL;
    public final C936710aNG LJ;
    public final C936700aNF LJFF;
    public final C936690aNE LJI;
    public final C936660aNB LJII;
    public final BackupSeiIndicator LJIIIIZZ;
    public boolean LJIIIZ;
    public final AObjectS160S0100000_22 LJIIJ;
    public final AObjectS160S0100000_22 LJIIJJI;
    public final C936680aND LJIIL;

    @Override // X.InterfaceC15814060z
    public final void LIZIZ() {
        C069B.LIZ(hashCode(), "BackupSeiGuest", "call attach", true);
        this.LIZIZ.getEventHub().getSeiUpdate().observeForever(this.LJIIJ);
        this.LIZIZ.getEventHub().getPtsUpdate().observeForever(this.LJIIJJI);
        this.LIZJ.LIZIZ(MessageType.BACKUP_SEI_MESSAGE.getIntType(), this.LJIIL);
        this.LJIIIIZZ.getClass();
    }

    @Override // X.InterfaceC15814060z
    public final void detach() {
        C069B.LIZ(hashCode(), "BackupSeiGuest", "call detach", true);
        this.LIZIZ.getEventHub().getSeiUpdate().removeObserver(this.LJIIJ);
        this.LIZIZ.getEventHub().getPtsUpdate().removeObserver(this.LJIIJJI);
        this.LIZJ.LIZ(MessageType.BACKUP_SEI_MESSAGE.getIntType(), this.LJIIL);
        C936660aNB c936660aNB = this.LJII;
        boolean z = c936660aNB.LIZLLL;
        c936660aNB.LIZIZ(System.currentTimeMillis() - c936660aNB.LJ, z, z);
        BackupSeiIndicator backupSeiIndicator = this.LJIIIIZZ;
        backupSeiIndicator.getClass();
        BackupSeiIndicator.FinishType finishType = BackupSeiIndicator.FinishType.LEAVE_ROOM;
        backupSeiIndicator.LIZ(finishType);
        backupSeiIndicator.LIZIZ(finishType);
    }

    @Override // X.InterfaceC936780aNN
    public final void LIZLLL(boolean z) {
        this.LJIIIZ = z;
        C936660aNB c936660aNB = this.LJII;
        boolean z2 = c936660aNB.LIZLLL;
        if (z2 != z) {
            c936660aNB.LIZIZ(System.currentTimeMillis() - c936660aNB.LJ, z2, z);
            c936660aNB.LIZLLL = z;
            c936660aNB.LJ = System.currentTimeMillis();
        }
        this.LJI.LIZLLL = this.LJIIIZ;
    }

    @Override // X.InterfaceC936730aNI
    public final void LIZJ(BackupSeiMessage msg, List<BackupSeiModel> totalBackupSeiList, List<BackupSeiModel> backupSeiListPerMsg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(totalBackupSeiList, "totalBackupSeiList");
        Intrinsics.checkNotNullParameter(backupSeiListPerMsg, "backupSeiListPerMsg");
        BackupSeiIndicator backupSeiIndicator = this.LJIIIIZZ;
        String source = msg.getSource();
        msg.getStreamId();
        backupSeiIndicator.getClass();
        if (source != null) {
            Iterator it = CollectionsKt___CollectionsKt.sortedWith(backupSeiListPerMsg, new AComparatorS59S0000000_5(3)).iterator();
            while (it.hasNext()) {
                backupSeiIndicator.LIZJ((BackupSeiModel) it.next(), source);
            }
        }
        C936690aNE c936690aNE = this.LJI;
        c936690aNE.getClass();
        c936690aNE.LJ = totalBackupSeiList;
    }

    @Override // X.InterfaceC936770aNM
    public final void LIZ(BackupSeiModel seiModel, long j, long j2) throws JSONException {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        C069B.LIZIZ("BackupSeiGuest", "call dispatchBackupSei");
        C936660aNB c936660aNB = this.LJII;
        c936660aNB.getClass();
        List<String> seiKeyList = seiModel.getSeiKeyList();
        if (seiKeyList != null && seiKeyList.contains("app_data") && System.currentTimeMillis() - c936660aNB.LJI > 15000) {
            long pts = seiModel.getPts();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("backup_pts_diff", j2);
            jSONObject.put("backup_pts", pts);
            jSONObject.put("cdn_pts", j);
            c936660aNB.LIZ(jSONObject);
            C0CKT.LJIJJ(LinkMonitorData.BackupSeiConsumePtsDiff, jSONObject, 0, null, false, 28);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.BackupSei, MultiTraceData$TraceEvent.BackupSei, "backup_sei_consume_diff", 0, null, jSONObject, 88);
            c936660aNB.LJI = System.currentTimeMillis();
        }
        BackupSeiIndicator backupSeiIndicator = this.LJIIIIZZ;
        backupSeiIndicator.getClass();
        if (seiModel.getSeiIndex() > backupSeiIndicator.LJFF) {
            backupSeiIndicator.LJI++;
            backupSeiIndicator.LJFF = seiModel.getSeiIndex();
        }
        InterfaceC909120Zel interfaceC909120Zel = this.LIZLLL;
        String backupSei = seiModel.getBackupSei();
        if (backupSei == null) {
            backupSei = "";
        }
        interfaceC909120Zel.onSei(backupSei, new C0C61(true, seiModel.getBackupFromSource(), seiModel.getPts(), j, j2, this.LIZ));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0aND] */
    public C936670aNC(IRoom room, int i, ILivePlayerClient livePlayerClient, InterfaceC909130Zem messageManager, InterfaceC909120Zel listener) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(livePlayerClient, "livePlayerClient");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = room;
        this.LIZIZ = livePlayerClient;
        this.LIZJ = messageManager;
        this.LIZLLL = listener;
        this.LJ = new C936710aNG(this);
        this.LJFF = new C936700aNF(this);
        this.LJI = new C936690aNE(this);
        this.LJII = new C936660aNB(livePlayerClient, i);
        this.LJIIIIZZ = new BackupSeiIndicator(livePlayerClient, i);
        this.LJIIIZ = true;
        this.LJIIJ = new AObjectS160S0100000_22(this, 284);
        this.LJIIJJI = new AObjectS160S0100000_22(this, 283);
        this.LJIIL = new OnMessageListener() { // from class: X.0aND
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                boolean z;
                boolean z2;
                String backupSeiListStr;
                long pts;
                int iNextIndex;
                if (iMessage instanceof BackupSeiMessage) {
                    this.a.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receiveBackupSeiMessage, msgId = ");
                    BackupSeiMessage backupSeiMessage = (BackupSeiMessage) iMessage;
                    sb.append(backupSeiMessage.getMessageId());
                    sb.append(", streamId = ");
                    sb.append(backupSeiMessage.getStreamId());
                    sb.append(", source = ");
                    sb.append(backupSeiMessage.getSource());
                    sb.append(", backupSeiListStr = ");
                    sb.append(backupSeiMessage.getBackupSeiListStr());
                    C069B.LIZIZ("BackupSeiGuest", StringBuilderCache.release(sb));
                    this.a.LJII.getClass();
                    C936710aNG c936710aNG = this.a.LJ;
                    c936710aNG.getClass();
                    c936710aNG.LIZJ++;
                    if (System.currentTimeMillis() - c936710aNG.LIZIZ > C936710aNG.LIZLLL) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c936710aNG.LIZJ > C936710aNG.LJ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && z2) {
                        c936710aNG.LIZ.LIZLLL(false);
                    }
                    if (!this.a.LJIIIZ && (backupSeiListStr = backupSeiMessage.getBackupSeiListStr()) != null) {
                        C936700aNF c936700aNF = this.a.LJFF;
                        c936700aNF.getClass();
                        ArrayList<BackupSeiModel> arrayList = new ArrayList();
                        try {
                            Object objFromJson = C0E5W.LIZJ.fromJson(backupSeiListStr, new TypeToken<List<? extends BackupSeiModel>>() { // from class: X.0aNJ
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            arrayList = (List) objFromJson;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.bac18.co.bac19", "pabac1seiper12me", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        BackupSeiModel backupSeiModel = (BackupSeiModel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        long pts2 = 0;
                        if (backupSeiModel != null) {
                            pts = backupSeiModel.getPts();
                        } else {
                            pts = 0;
                        }
                        BackupSeiModel backupSeiModel2 = (BackupSeiModel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        if (backupSeiModel2 != null) {
                            pts2 = backupSeiModel2.getPts();
                        }
                        for (BackupSeiModel backupSeiModel3 : arrayList) {
                            if (backupSeiModel3.getPts() > pts) {
                                pts = backupSeiModel3.getPts();
                            }
                            if (backupSeiModel3.getPts() < pts2) {
                                pts2 = backupSeiModel3.getPts();
                            }
                        }
                        if (pts - pts2 <= PageSessionHandleDelay.DEFAULT) {
                            List<BackupSeiModel> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS59S0000000_5(5));
                            for (BackupSeiModel backupSeiModel4 : listSortedWith) {
                                String source = backupSeiMessage.getSource();
                                if (source == null) {
                                    source = "unknown";
                                }
                                backupSeiModel4.setBackupFromSource(source);
                            }
                            BackupSeiModel backupSeiModel5 = (BackupSeiModel) CollectionsKt___CollectionsKt.lastOrNull((List) c936700aNF.LIZJ);
                            BackupSeiModel backupSeiModel6 = (BackupSeiModel) CollectionsKt___CollectionsKt.firstOrNull(listSortedWith);
                            if (backupSeiModel5 != null && backupSeiModel6 != null && backupSeiModel5.getPts() - backupSeiModel6.getPts() > 1000) {
                                ((ArrayList) c936700aNF.LIZJ).clear();
                                int iHashCode = c936700aNF.hashCode();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("clearBackupSeiIfNewPtsException, lastPts = ");
                                sb2.append(backupSeiModel5.getPts());
                                sb2.append(", nextPts = ");
                                sb2.append(backupSeiModel6.getPts());
                                C069B.LIZ(iHashCode, "BackupSeiReceiver", StringBuilderCache.release(sb2), true);
                            }
                            ((ArrayList) c936700aNF.LIZJ).addAll(listSortedWith);
                            CollectionsKt___CollectionsKt.sortedWith(c936700aNF.LIZJ, new AComparatorS59S0000000_5(6));
                            ArrayList arrayList2 = (ArrayList) c936700aNF.LIZJ;
                            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    if (c936700aNF.LIZLLL - ((BackupSeiModel) listIterator.previous()).getPts() > 1000) {
                                        iNextIndex = listIterator.nextIndex();
                                        break;
                                    }
                                } else {
                                    iNextIndex = -1;
                                    break;
                                }
                            }
                            if (iNextIndex > 0) {
                                ((ArrayList) c936700aNF.LIZJ).subList(0, iNextIndex).clear();
                                int iHashCode2 = c936700aNF.hashCode();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("clearBackupSeiIfTimeout, timeoutItemFirstIndex = ");
                                sb3.append(iNextIndex);
                                sb3.append(", currBackupSeiListSize = ");
                                sb3.append(((ArrayList) c936700aNF.LIZJ).size());
                                C069B.LIZ(iHashCode2, "BackupSeiReceiver", StringBuilderCache.release(sb3), true);
                            }
                            if (c936700aNF.LIZIZ.LIZIZ()) {
                                Iterator it = ((ArrayList) c936700aNF.LIZJ).iterator();
                                int i2 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((BackupSeiModel) it.next()).getPts() - c936700aNF.LIZLLL > c936700aNF.LIZIZ.LIZ()) {
                                        if (i2 >= 0) {
                                            ((ArrayList) c936700aNF.LIZJ).subList(i2, ((ArrayList) c936700aNF.LIZJ).size() - 1).clear();
                                            int iHashCode3 = c936700aNF.hashCode();
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("clearBackupSeiIfTimeout, timeoutItemLastIndex = ");
                                            sb4.append(i2);
                                            sb4.append(", currBackupSeiListSize = ");
                                            sb4.append(((ArrayList) c936700aNF.LIZJ).size());
                                            C069B.LIZ(iHashCode3, "BackupSeiReceiver", StringBuilderCache.release(sb4), true);
                                        }
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                        c936700aNF.LIZ.LIZJ(backupSeiMessage, c936700aNF.LIZJ, arrayList);
                    }
                }
            }
        };
    }
}

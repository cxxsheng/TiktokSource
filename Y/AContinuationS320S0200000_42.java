package Y;

import X.C421701dk;
import X.InterfaceC1094210eTI;
import X.InterfaceC20696215rx;
import X.InterfaceC20699815sX;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorDotAck;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorLogger;
import com.ss.android.ugc.aweme.favorites.adapter.MediaMixAndNewMixListAdapter;
import com.ss.android.ugc.aweme.favorites.adapter.MediaMixListAdapter;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.CommerceException;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppQrShareDialog;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeWebViewDialog;
import com.ss.android.ugc.aweme.share.ProfileQrShareDialog;
import com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AContinuationS320S0200000_42 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object then$3(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        return ((MiniAppQrShareDialog) aContinuationS320S0200000_42.l0).lambda$saveShareImg$2((MiniAppQrShareDialog.c) aContinuationS320S0200000_42.l1, task);
    }

    public static final Object then$4(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        return ((QRCodeWebViewDialog) aContinuationS320S0200000_42.l0).lambda$clickShare$0((InterfaceC1094210eTI) aContinuationS320S0200000_42.l1, task);
    }

    public static final Object then$5(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        return ((QRCodeWebViewDialog) aContinuationS320S0200000_42.l0).lambda$clickShare$1((InterfaceC1094210eTI) aContinuationS320S0200000_42.l1, task);
    }

    public static final Object then$6(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        return ((CommonQrShareDialog) aContinuationS320S0200000_42.l0).lambda$saveShareImg$2((InterfaceC20696215rx) aContinuationS320S0200000_42.l1, task);
    }

    public static final Object then$7(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        return ((ProfileQrShareDialog) aContinuationS320S0200000_42.l0).lambda$saveShareImg$2((InterfaceC20696215rx) aContinuationS320S0200000_42.l1, task);
    }

    public static final Object then$8(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        return ((com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.MiniAppQrShareDialog) aContinuationS320S0200000_42.l0).lambda$saveShareImg$2((InterfaceC20699815sX) aContinuationS320S0200000_42.l1, task);
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        int size;
        if (!task.isFaulted() && !task.isCancelled()) {
            MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter = (MediaMixAndNewMixListAdapter) aContinuationS320S0200000_42.l0;
            mediaMixAndNewMixListAdapter.getClass();
            List currentList = DiffableAdapter.DefaultImpls.getCurrentList(mediaMixAndNewMixListAdapter);
            int size2 = currentList.size();
            List<MixStruct> list = ((MediaMixAndNewMixListAdapter) aContinuationS320S0200000_42.l0).C;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            int i = size2 - size;
            if (i >= 0) {
                List listSubList = currentList.subList(0, i);
                List<MixStruct> list2 = ((MediaMixAndNewMixListAdapter) aContinuationS320S0200000_42.l0).C;
                if (list2 != null) {
                    list2.clear();
                }
                MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter2 = (MediaMixAndNewMixListAdapter) aContinuationS320S0200000_42.l0;
                mediaMixAndNewMixListAdapter2.C = null;
                DiffableAdapter.DefaultImpls.submitList(mediaMixAndNewMixListAdapter2, listSubList, null);
                View view = (View) aContinuationS320S0200000_42.l1;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        } else {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络似乎不太稳定，请稍后重试");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        int size;
        if (!task.isFaulted() && !task.isCancelled()) {
            MediaMixListAdapter mediaMixListAdapter = (MediaMixListAdapter) aContinuationS320S0200000_42.l0;
            mediaMixListAdapter.getClass();
            List currentList = DiffableAdapter.DefaultImpls.getCurrentList(mediaMixListAdapter);
            int size2 = currentList.size();
            List<MixStruct> list = ((MediaMixListAdapter) aContinuationS320S0200000_42.l0).C;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            int i = size2 - size;
            if (i >= 0) {
                List listSubList = currentList.subList(0, i);
                List<MixStruct> list2 = ((MediaMixListAdapter) aContinuationS320S0200000_42.l0).C;
                if (list2 != null) {
                    list2.clear();
                }
                MediaMixListAdapter mediaMixListAdapter2 = (MediaMixListAdapter) aContinuationS320S0200000_42.l0;
                mediaMixListAdapter2.C = null;
                DiffableAdapter.DefaultImpls.submitList(mediaMixListAdapter2, listSubList, null);
                View view = (View) aContinuationS320S0200000_42.l1;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        } else {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络似乎不太稳定，请稍后重试");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS320S0200000_42 aContinuationS320S0200000_42, Task task) {
        Integer numValueOf;
        List<AnchorPublishStruct> arrayList;
        String logId;
        IAnchorLogger iAnchorLoggerLIZLLL;
        Object next;
        int type;
        Sequence sequenceAsSequence;
        Sequence sequenceFilterNotNull;
        Sequence sequenceFilter;
        C421701dk c421701dk = (C421701dk) task.getResult();
        if (c421701dk != null) {
            BaseAnchorListManager baseAnchorListManager = (BaseAnchorListManager) aContinuationS320S0200000_42.l0;
            Function1 function1 = (Function1) aContinuationS320S0200000_42.l1;
            if (c421701dk.LIZJ() == 0) {
                baseAnchorListManager.LIZLLL = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success memory list = ");
                sb.append(baseAnchorListManager.LJIIIZ().size());
                sb.append("  network list = ");
                List<AnchorPublishStruct> listLIZ = c421701dk.LIZ();
                if (listLIZ != null) {
                    numValueOf = Integer.valueOf(listLIZ.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                List<AnchorPublishStruct> listLIZ2 = c421701dk.LIZ();
                if (listLIZ2 == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(listLIZ2)) == null || (sequenceFilterNotNull = SequencesKt___SequencesKt.filterNotNull(sequenceAsSequence)) == null || (sequenceFilter = SequencesKt___SequencesKt.filter(sequenceFilterNotNull, AFLambdaS401S0000000_42.get$arr$(35))) == null || (arrayList = SequencesKt___SequencesKt.toMutableList(sequenceFilter)) == null) {
                    arrayList = new ArrayList<>();
                }
                synchronized (baseAnchorListManager) {
                    baseAnchorListManager.LJ = arrayList;
                    Task.callInBackground(new ACallableS429S0100000_42(baseAnchorListManager, 6));
                }
                StringBuilder sb2 = new StringBuilder("fetch anchor list success: ");
                ArrayList arrayList2 = new ArrayList();
                List<AnchorPublishStruct> listLIZ3 = c421701dk.LIZ();
                if (listLIZ3 != null) {
                    for (AnchorPublishStruct anchorPublishStruct : listLIZ3) {
                        if (anchorPublishStruct != null) {
                            type = anchorPublishStruct.getType();
                        } else {
                            type = -1;
                        }
                        arrayList2.add(Integer.valueOf(type));
                    }
                }
                sb2.append(arrayList2);
                sb2.append(", logId = ");
                Extra extraLIZIZ = c421701dk.LIZIZ();
                if (extraLIZIZ != null) {
                    logId = extraLIZIZ.getLogId();
                } else {
                    logId = null;
                }
                sb2.append(logId);
                ALog.d("AnchorListManager", sb2.toString());
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorLogger.class, false);
                if (serviceFromMap != null) {
                    iAnchorLoggerLIZLLL = (IAnchorLogger) serviceFromMap;
                } else {
                    iAnchorLoggerLIZLLL = AnchorLogger.LIZLLL();
                }
                if (iAnchorLoggerLIZLLL != null) {
                    iAnchorLoggerLIZLLL.LIZ(baseAnchorListManager.LJIIIZ());
                }
                baseAnchorListManager.LJIILL(baseAnchorListManager.LJIIIZ());
                try {
                    Iterator<T> it = baseAnchorListManager.LJIIIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AnchorPublishStruct anchorPublishStruct2 = (AnchorPublishStruct) next;
                    if (anchorPublishStruct2 != null) {
                        JSONObject jSONObject = new JSONObject(anchorPublishStruct2.LIZLLL());
                        Keva keva = AnchorDotAck.LIZ;
                        baseAnchorListManager.LIZIZ.storeBoolean("show_entry_red_dot", jSONObject.optBoolean("show_entry_red_dot", false));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.bas18", "hatra23sdot", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("AnchorListManager saveData Exception: " + e);
                    CrashlyticsWrapper.logException(new CommerceException(e));
                }
                Task.callInBackground(new ACallableS429S0100000_42(baseAnchorListManager, 7));
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                    return null;
                }
            } else if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS320S0200000_42(Object obj, BaseAnchorListManager baseAnchorListManager, Function1<? super Boolean, Unit> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = baseAnchorListManager;
    }
}

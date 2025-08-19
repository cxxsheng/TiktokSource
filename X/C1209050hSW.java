package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209050hSW extends AbstractC1209070hSY {
    public final AiContainerScene LJ;
    public final HandlerC1209100hSb LJFF;

    public final void LJIIIZ() {
        AiCopilotState aiCopilotState;
        AiCopilotState aiCopilotState2;
        List<C1209370hT2> listLIZJ;
        List<C1205890hNQ> listLIZIZ;
        Object next;
        C404470Fmk c404470FmkLIZ;
        C404480Fml c404480FmlLIZ;
        String strLIZ;
        Integer numLJ;
        List<C1209370hT2> listEmptyList;
        C1209030hSU c1209030hSU = this.LIZLLL;
        List<C1209370hT2> listLIZJ2 = null;
        Object objFromJson = null;
        list = null;
        list = null;
        list = null;
        list = null;
        list = null;
        list = null;
        List<C1209370hT2> list = null;
        if (c1209030hSU != null) {
            aiCopilotState = c1209030hSU.LIZIZ;
        } else {
            aiCopilotState = null;
        }
        AiCopilotState aiCopilotState3 = AiCopilotState.HIDE;
        if (aiCopilotState != aiCopilotState3 && aiCopilotState != (aiCopilotState2 = AiCopilotState.FINISH)) {
            C1209140hSf c1209140hSfLJ = LJ();
            boolean zLJII = LJII();
            if (c1209140hSfLJ == null && !zLJII) {
                C1208440hRX c1208440hRX = this.LIZJ;
                if (c1208440hRX != null) {
                    C1209130hSe c1209130hSe = c1208440hRX.LIZLLL;
                    if (c1209130hSe != null && !c1209130hSe.LIZ) {
                        list = c1209130hSe.LIZIZ;
                    } else if (c1208440hRX != null && (listLIZIZ = c1208440hRX.LIZIZ()) != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = listLIZIZ.iterator();
                        while (it.hasNext()) {
                            C1209150hSg c1209150hSgLIZ = ((C1205890hNQ) it.next()).LIZ();
                            if (c1209150hSgLIZ == null || (listEmptyList = c1209150hSgLIZ.LIZIZ()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList);
                        }
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                C1209370hT2 c1209370hT2 = (C1209370hT2) next;
                                if (c1209370hT2 != null && (numLJ = c1209370hT2.LJ()) != null && numLJ.intValue() == 4) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1209370hT2 c1209370hT22 = (C1209370hT2) next;
                        if (c1209370hT22 != null && (c404470FmkLIZ = c1209370hT22.LIZ()) != null && (c404480FmlLIZ = c404470FmkLIZ.LIZ()) != null && (strLIZ = c404480FmlLIZ.LIZ()) != null) {
                            Type type = new TypeToken<List<? extends C1209370hT2>>() { // from class: X.0hSk
                            }.getType();
                            Gson gsonInstance = C898070Z4w.LIZ;
                            Intrinsics.checkNotNullParameter(gsonInstance, "gsonInstance");
                            try {
                                objFromJson = gsonInstance.fromJson(strLIZ, type);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.ut.JsonUtilsKt", "safeParseJson", "java/lang/Exception", ProfileManager.VERSION);
                                Lazy lazy = SearchTool.LIZ;
                                SearchTool.LIZLLL(e);
                                Lazy lazy2 = SearchTool.LIZ;
                                SearchTool.LJIIL("SearchCommonCustomCrash", e);
                            }
                            list = (List) objFromJson;
                        }
                    }
                }
                if (LJI()) {
                    if (list != null && !list.isEmpty()) {
                        C1208440hRX c1208440hRX2 = this.LIZJ;
                        if (c1208440hRX2 != null) {
                            c1208440hRX2.LIZLLL = new C1209130hSe(false, list);
                        }
                        c1209030hSU = new C1209030hSU(C1207350hPm.LIZ(this.LJ), AiCopilotState.PROGRESS, null, null, 60);
                    } else {
                        c1209030hSU = new C1209030hSU(C1207350hPm.LIZ(this.LJ), AiCopilotState.HIDE, null, null, 60);
                    }
                } else if (c1209030hSU != null && c1209030hSU.LIZIZ != null) {
                    AiCopilotState aiCopilotState4 = c1209030hSU.LIZIZ;
                    if (aiCopilotState4 == AiCopilotState.QUESTION_ANALYZE) {
                        c1209030hSU = new C1209030hSU(SearchTool.LJIIIIZZ(R.string.__res_0x7f1177eb), AiCopilotState.CHECK_INFORMATION, null, null, 60);
                    } else if (aiCopilotState4 == AiCopilotState.CHECK_INFORMATION) {
                        if (list != null && !list.isEmpty()) {
                            c1209030hSU = new C1209030hSU(C1207350hPm.LIZ(this.LJ), AiCopilotState.PROGRESS, null, null, 60);
                        } else {
                            c1209030hSU = new C1209030hSU(SearchTool.LJIIIIZZ(R.string.__res_0x7f11780a), AiCopilotState.PROGRESS, null, null, 60);
                        }
                    }
                } else {
                    c1209030hSU = new C1209030hSU(SearchTool.LJIIIIZZ(R.string.__res_0x7f117807), AiCopilotState.QUESTION_ANALYZE, null, null, 60);
                }
            } else {
                C1208440hRX c1208440hRX3 = this.LIZJ;
                if (c1208440hRX3 != null) {
                    if (c1209140hSfLJ != null) {
                        listLIZJ = c1209140hSfLJ.LIZJ();
                    } else {
                        listLIZJ = null;
                    }
                    c1208440hRX3.LIZLLL = new C1209130hSe(true, listLIZJ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HideRefCountCopilotStateHolder: processNextCopilotState isRevokeAction=");
                sb.append(zLJII);
                sb.append(' ');
                sb.append(this.LIZIZ);
                C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
                if (c1209140hSfLJ != null) {
                    listLIZJ2 = c1209140hSfLJ.LIZJ();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HideRefCountCopilotStateHolder: getFinalCopilotContent ");
                sb2.append(this.LIZIZ);
                C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb2));
                if (listLIZJ2 != null && !listLIZJ2.isEmpty()) {
                    c1209030hSU = new C1209030hSU(LIZLLL(C1207350hPm.LIZ(this.LJ)), aiCopilotState2, LJFF(), null, 56);
                } else {
                    c1209030hSU = new C1209030hSU(C1207350hPm.LIZ(this.LJ), aiCopilotState3, null, null, 60);
                }
            }
            AiCopilotState aiCopilotState5 = c1209030hSU.LIZIZ;
            if (aiCopilotState5 != AiCopilotState.QUESTION_ANALYZE && aiCopilotState5 != AiCopilotState.CHECK_INFORMATION) {
                QmiHandler.removeMessages2(this.LJFF, 1);
                LJIIIIZZ(c1209030hSU);
            } else {
                if (QmiHandler.hasMessages2(this.LJFF, 1)) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("HideRefCountCopilotStateHolder: processNextCopilotState start 2s handler delay ");
                sb3.append(this.LIZIZ);
                C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb3));
                LJIIIIZZ(c1209030hSU);
                sendEmptyMessageDelayed(1, 2000L);
            }
        }
    }

    @Override // X.InterfaceC1209200hSl
    public final void LIZIZ(String str, C1208440hRX c1208440hRX) {
        this.LIZIZ = str;
        this.LIZJ = c1208440hRX;
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1209050hSW(AiContainerScene aiContainerScene, Function2<? super C1209030hSU, ? super C1208440hRX, Unit> copilotListener) {
        super(copilotListener);
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        Intrinsics.checkNotNullParameter(copilotListener, "copilotListener");
        this.LJ = aiContainerScene;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hSb
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("HideRefCountCopilotStateHolder: processNextCopilotState after 2s handler delay, ");
                    sb.append(this.r.LIZIZ);
                    C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
                    this.r.LJIIIZ();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HideRefCountCopilotStateHolder_<init>_mainHandler");
        this.LJFF = (HandlerC1209100hSb) transmitHandler;
    }
}

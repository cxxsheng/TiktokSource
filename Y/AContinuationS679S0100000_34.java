package Y;

import X.AbstractC1743300vMD;
import X.C1740410vHY;
import X.C1740710vI2;
import X.C1741110vIg;
import X.C1741480vJH;
import X.C1741500vJJ;
import X.C1741820vJp;
import X.C1741900vJx;
import X.C1742520vKx;
import X.C1742560vL1;
import X.C1742600vL5;
import X.C1742970vLg;
import X.C1743240vM7;
import X.C1743250vM8;
import X.C1743260vM9;
import X.C1743270vMA;
import X.C1743310vME;
import X.C1743530vMa;
import X.C1744910vOo;
import X.C1745020vOz;
import X.C1746240vQx;
import X.C1751110vYo;
import X.C1AZ8;
import X.C404880FnP;
import X.C470940ISb;
import X.C527190KfC;
import X.C558610Lom;
import X.C558620Lon;
import X.InterfaceC1741830vJq;
import X.InterfaceC1742070vKE;
import X.InterfaceC1743140vLx;
import X.InterfaceC1746250vQy;
import X.InterfaceC1746300vR3;
import X.InterfaceC558330LoK;
import X.RunnableC1746280vR1;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.ActionBarCloneXNetFetcher;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.ReplyCloneXNetFetcher;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiResponse;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.experiment.ABImEmojiBadApiOpt;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiResponse;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.systememoji.SystemEmojiResManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.situation.FastReplySituation;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationViewModel;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public class AContinuationS679S0100000_34 implements Continuation {
    public final int $t;
    public Object l0;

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
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            case 21:
                return then$21(this, task);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return then$22(this, task);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return then$23(this, task);
            case 24:
                return then$24(this, task);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return then$25(this, task);
            case 26:
                return then$26(this, task);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return then$27(this, task);
            case 28:
                return then$28(this, task);
            default:
                return null;
        }
    }

    public AContinuationS679S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$15(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        ((C1751110vYo) aContinuationS679S0100000_34.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        ((C1741110vIg) aContinuationS679S0100000_34.l0).LJIIIIZZ();
        return null;
    }

    public static final Object then$9(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        ((C1741110vIg) aContinuationS679S0100000_34.l0).LJIIIIZZ();
        return null;
    }

    public AContinuationS679S0100000_34(Callback callback, int i) {
        this.$t = i;
        if (19 - i != 0) {
            this.l0 = callback;
        } else {
            this.l0 = callback;
        }
    }

    public static final Object then$0(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        CloneXEmojiResponse cloneXEmojiResponse = (CloneXEmojiResponse) task.getResult();
        if (cloneXEmojiResponse != null) {
            ((ActionBarCloneXNetFetcher) aContinuationS679S0100000_34.l0).LIZ.LIZIZ(C1743270vMA.LIZIZ(cloneXEmojiResponse));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        CloneXEmojiResponse cloneXEmojiResponse = (CloneXEmojiResponse) task.getResult();
        if (cloneXEmojiResponse != null) {
            ((ReplyCloneXNetFetcher) aContinuationS679S0100000_34.l0).LIZ.LIZIZ(C1743270vMA.LIZIZ(cloneXEmojiResponse));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Intrinsics.checkNotNull(task);
        InterfaceC1742070vKE interfaceC1742070vKE = ((AudioEmojiSource) aContinuationS679S0100000_34.l0).LIZIZ;
        if (interfaceC1742070vKE != null) {
            interfaceC1742070vKE.LIZ(new C1740410vHY(C1741900vJx.LIZ));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$12(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted()) {
            if (task.getError() != null) {
                ((C1742520vKx) aContinuationS679S0100000_34.l0).al1().LIZIZ(task.getError());
            } else {
                ((C1742520vKx) aContinuationS679S0100000_34.l0).al1().LIZJ = false;
                ((C1742520vKx) aContinuationS679S0100000_34.l0).al1().LIZLLL();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$13(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Collection collection = (Collection) task.getResult();
        if (collection != null && !collection.isEmpty()) {
            C1742970vLg<C1742600vL5> c1742970vLgAl1 = ((C1742560vL1) aContinuationS679S0100000_34.l0).al1();
            C1742560vL1 c1742560vL1 = (C1742560vL1) aContinuationS679S0100000_34.l0;
            c1742970vLgAl1.LIZJ = c1742560vL1.e;
            c1742560vL1.al1().LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$17(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (((Boolean) task.getResult()).booleanValue()) {
            C1746240vQx c1746240vQx = (C1746240vQx) aContinuationS679S0100000_34.l0;
            InterfaceC1746250vQy interfaceC1746250vQy = c1746240vQx.LIZIZ;
            if (interfaceC1746250vQy != null) {
                String str = c1746240vQx.LIZJ;
                Intrinsics.checkNotNull(str);
                interfaceC1746250vQy.LIZ(str);
                return null;
            }
            return null;
        }
        InterfaceC1746250vQy interfaceC1746250vQy2 = ((C1746240vQx) aContinuationS679S0100000_34.l0).LIZIZ;
        if (interfaceC1746250vQy2 == null) {
            return null;
        }
        interfaceC1746250vQy2.LIZIZ(Reason.SAVE_ERROR);
        return null;
    }

    public static final Object then$18(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (((Boolean) task.getResult()).booleanValue()) {
            C1746240vQx c1746240vQx = (C1746240vQx) aContinuationS679S0100000_34.l0;
            InterfaceC1746250vQy interfaceC1746250vQy = c1746240vQx.LIZIZ;
            if (interfaceC1746250vQy != null) {
                String str = c1746240vQx.LIZJ;
                Intrinsics.checkNotNull(str);
                interfaceC1746250vQy.LIZ(str);
                return null;
            }
            return null;
        }
        InterfaceC1746250vQy interfaceC1746250vQy2 = ((C1746240vQx) aContinuationS679S0100000_34.l0).LIZIZ;
        if (interfaceC1746250vQy2 == null) {
            return null;
        }
        interfaceC1746250vQy2.LIZIZ(Reason.SAVE_ERROR);
        return null;
    }

    public static final Object then$19(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        if (task.getResult() != null) {
            try {
                List list = (List) ((Task) task.getResult()).getResult();
                Callback callback = (Callback) aContinuationS679S0100000_34.l0;
                if (callback != null) {
                    callback.run(list);
                    return null;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.ChatRoomApiUtil$5", "the2", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final Object then$20(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Boolean bool;
        if (task != null && task.isCompleted() && (bool = (Boolean) task.getResult()) != null && bool.booleanValue()) {
            GroupMemberServiceLogic groupMemberServiceLogic = (GroupMemberServiceLogic) aContinuationS679S0100000_34.l0;
            ((ListLogicApi) groupMemberServiceLogic.f.getValue(groupMemberServiceLogic, GroupMemberServiceLogic.l[0])).refresh();
            return null;
        }
        return null;
    }

    public static final Object then$21(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        final C1743530vMa c1743530vMa = (C1743530vMa) aContinuationS679S0100000_34.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        c1743530vMa.getClass();
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH.LIZ.LIZLLL((List) result, null, new InterfaceC1741830vJq() { // from class: X.0vMZ
            @Override // X.InterfaceC1741830vJq
            public final void onError(String toastMsg) {
                Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realBatchCreate onError!toastMsg->");
                sb.append(toastMsg);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                c1743530vMa.LJ.onNext(C0M5K.LIZ);
                C1745020vOz.LIZJ(C1740710vI2.LIZJ(), toastMsg, 12);
                c1743530vMa.LIZJ(true);
            }

            @Override // X.InterfaceC1741830vJq
            public final void LIZ(int i, List emojiList) {
                Intrinsics.checkNotNullParameter(emojiList, "emojiList");
                if (c1743530vMa.LIZLLL.get()) {
                    return;
                }
                c1743530vMa.LJ.onNext(C0M5M.LIZ);
                C1745020vOz.LJ(C1740710vI2.LIZJ(), c1743530vMa.LIZ(2, i));
            }

            @Override // X.InterfaceC1741830vJq
            public final void LJIILJJIL(int i, int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realBatchCreate onFailed!createStatusCode->");
                sb.append(i);
                sb.append(",errorCode->");
                sb.append(i2);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                if (c1743530vMa.LIZLLL.get()) {
                    return;
                }
                c1743530vMa.LJ.onNext(C0M5K.LIZ);
                C1745020vOz.LIZJ(C1740710vI2.LIZJ(), c1743530vMa.LIZ(3, i), 12);
            }

            @Override // X.InterfaceC1741830vJq
            public final void LIZIZ(int i, String str, C1741810vJo result2) {
                int i2;
                Integer numValueOf;
                String str2;
                String str3;
                int i3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                Emoji emoji;
                int i4;
                Intrinsics.checkNotNullParameter(result2, "result");
                C1743530vMa c1743530vMa2 = c1743530vMa;
                c1743530vMa2.LJFF.LIZJ = SystemClock.uptimeMillis();
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                C1743580vMf c1743580vMf = c1743530vMa2.LJFF;
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJIJJLI(c1743580vMf.LIZJ - c1743580vMf.LIZIZ, "duration");
                c1849320y7D.LJIL(result2.LIZLLL, "result_code");
                c1849320y7D.LJIL(c1743530vMa2.LJI, "total_count");
                int i5 = 1;
                if (result2.LIZLLL == 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                c1849320y7D.LJIL(i2, "succeed");
                ArrayList<Emoji> arrayList = result2.LJFF;
                String str9 = null;
                if (arrayList != null) {
                    numValueOf = Integer.valueOf(arrayList.size());
                } else {
                    numValueOf = null;
                }
                c1849320y7D.LJI(numValueOf, "success_count");
                C1866710yZG.LJFF("im_batch_set_emoji", c1849320y7D.builder());
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LJIL(c1743530vMa2.LJI, "count");
                C1743580vMf c1743580vMf2 = c1743530vMa2.LJFF;
                c1849320y7D2.LJIJJLI(c1743580vMf2.LIZJ - c1743580vMf2.LIZ, "duration");
                C1866710yZG.LJFF("im_batch_generate_emoji_summary", c1849320y7D2.builder());
                Map<String, String> map = c1743530vMa2.LIZIZ;
                if (map != null) {
                    str2 = map.get(Scene.SCENE_SERVICE);
                } else {
                    str2 = null;
                }
                Map<String, String> map2 = c1743530vMa2.LIZIZ;
                if (map2 != null) {
                    str3 = map2.get("chat_type");
                } else {
                    str3 = null;
                }
                ArrayList arrayList2 = new ArrayList();
                List<Integer> list = result2.LJII;
                if (list != null) {
                    int i6 = 0;
                    i3 = 0;
                    for (Object obj : list) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int iIntValue = ((Number) obj).intValue();
                        i3++;
                        ArrayList<Emoji> arrayList3 = result2.LJFF;
                        if (arrayList3 != null) {
                            emoji = (Emoji) CollectionsKt___CollectionsKt.getOrNull(arrayList3, i6);
                        } else {
                            emoji = null;
                        }
                        if (iIntValue == i5) {
                            i4 = 0;
                        } else {
                            i4 = 1;
                        }
                        arrayList2.add(new C1743510vMY(Integer.valueOf(i4), "success", emoji));
                        i6 = i7;
                        i5 = 1;
                    }
                } else {
                    i3 = 0;
                }
                ArrayList arrayList4 = new ArrayList();
                while (true) {
                    String str10 = "other_fail";
                    if (i3 >= c1743530vMa2.LJII) {
                        break;
                    }
                    i3++;
                    if (result2.LJI == 4) {
                        str10 = "upper_limit_fail";
                    }
                    arrayList2.add(new C1743510vMY(null, str10, null));
                    arrayList4.add(new C1743550vMc(2, Integer.valueOf(result2.LJI), "batch_create_fail"));
                }
                if (i3 < c1743530vMa2.LJI) {
                    List<C1743540vMb> list2 = c1743530vMa2.LIZJ;
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it = ((ArrayList) list2).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((C1743540vMb) next).b != 1) {
                            arrayList5.add(next);
                        }
                    }
                    Iterator it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        C1743540vMb c1743540vMb = (C1743540vMb) it2.next();
                        if (c1743540vMb.b == 3) {
                            long j = c1743540vMb.e;
                            if (j == -3) {
                                str8 = "too_small_fail";
                            } else if (j != -4) {
                                str8 = "other_fail";
                            } else {
                                str8 = "too_large_fail";
                            }
                            arrayList2.add(new C1743510vMY(null, str8, null));
                            arrayList4.add(new C1743550vMc(1, c1743540vMb.f, Integer.valueOf((int) c1743540vMb.e), c1743540vMb.h, c1743540vMb.g));
                        } else {
                            arrayList2.add(new C1743510vMY(null, "other_fail", null));
                            String str11 = c1743540vMb.f;
                            if (str11 == null) {
                                str11 = "upload_state_illegal";
                            }
                            arrayList4.add(new C1743550vMc(1, str11, -105, c1743540vMb.h, c1743540vMb.g));
                        }
                        i3++;
                    }
                }
                while (i3 < c1743530vMa2.LJI) {
                    arrayList2.add(new C1743510vMY(null, "other_fail", null));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("illegal report,reportCount=");
                    sb.append(i3);
                    sb.append(",initCount=");
                    sb.append(c1743530vMa2.LJI);
                    arrayList4.add(new C1743550vMc(0, -104, StringBuilderCache.release(sb)));
                    i3++;
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C1743510vMY c1743510vMY = (C1743510vMY) it3.next();
                    C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D3.LJJIFFI("emoji_type", "original");
                    c1849320y7D3.LJJIFFI(Scene.SCENE_SERVICE, str2);
                    c1849320y7D3.LJJIFFI("chat_type", str3);
                    c1849320y7D3.LJI(c1743510vMY.LIZ, "is_new");
                    c1849320y7D3.LJJIFFI("status", c1743510vMY.LIZIZ);
                    c1849320y7D3.LJJIFFI("emoji_source", "personal_upload");
                    Map<String, String> map3 = c1743530vMa2.LIZIZ;
                    if (map3 != null) {
                        str4 = map3.get("conversation_id");
                    } else {
                        str4 = str9;
                    }
                    c1849320y7D3.LJJIFFI("conversation_id", str4);
                    Map<String, String> map4 = c1743530vMa2.LIZIZ;
                    if (map4 != null) {
                        str5 = map4.get("to_user_id");
                    } else {
                        str5 = str9;
                    }
                    c1849320y7D3.LJJIFFI("to_user_id", str5);
                    Emoji emoji2 = c1743510vMY.LIZJ;
                    if (emoji2 != null) {
                        c1849320y7D3.LJJIFFI("emoji_id", String.valueOf(emoji2.getId()));
                    }
                    String str12 = "click_plus";
                    if (ABIMEmojiMobOpt.LIZ()) {
                        Map<String, String> map5 = c1743530vMa2.LIZIZ;
                        if (map5 != null) {
                            str9 = map5.get("mob_enter_from");
                        }
                        InterfaceC1739030vFK mobService = IMInternalProxy.get().getMobService();
                        if (str9 == null) {
                            str9 = "chat";
                        }
                        Map<String, String> map6 = c1743530vMa2.LIZIZ;
                        if (map6 != null && (str7 = map6.get("collect_emoji_enter_method")) != null) {
                            str12 = str7;
                        }
                        C1711430uWo c1711430uWoLIZ = mobService.LIZ("favorite_emoji_add_confirm", str9, str12);
                        Map<String, String> map7 = c1743530vMa2.LIZIZ;
                        if (map7 != null && (str6 = map7.get("conversation_id")) != null) {
                            c1711430uWoLIZ.LJ(IMInternalProxy.get().getMobService().LJFF(str6));
                        }
                        c1711430uWoLIZ.LIZLLL(c1849320y7D3.builder());
                        c1711430uWoLIZ.report();
                    } else {
                        c1849320y7D3.LJJIFFI("enter_from", str2);
                        c1849320y7D3.LJJIFFI("enter_method", "click_plus");
                        C1866710yZG.LJFF("favorite_emoji_add_confirm", c1849320y7D3.builder());
                    }
                    str9 = null;
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    C1743550vMc c1743550vMc = (C1743550vMc) it4.next();
                    C1849320y7D c1849320y7D4 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D4.LJIL(c1743550vMc.LIZ, "phase");
                    c1849320y7D4.LJI(c1743550vMc.LIZIZ, "error_code");
                    c1849320y7D4.LJJIFFI("error_msg", c1743550vMc.LIZJ);
                    c1849320y7D4.LJJIFFI("source", c1743550vMc.LIZLLL);
                    c1849320y7D4.LJI(c1743550vMc.LJ, "stage");
                    C1866710yZG.LJFF("batch_add_self_emoji_error", c1849320y7D4.builder());
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object then$23(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        InterfaceC1746300vR3 interfaceC1746300vR3 = (InterfaceC1746300vR3) aContinuationS679S0100000_34.l0;
        if (task.getResult() != null) {
            C470940ISb.LIZIZ(new RunnableC1746280vR1(interfaceC1746300vR3, (String) task.getResult()));
            IMLog.i("bitmap not null, save succeeded");
            return null;
        }
        C470940ISb.LIZIZ(new ARunnableS370S0100000_34(interfaceC1746300vR3, 5));
        IMLog.LIZJ("bitmap not null, save failed");
        return null;
    }

    public static final Object then$25(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        Object result;
        Callback callback = (Callback) aContinuationS679S0100000_34.l0;
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        if (task.isCompleted() && task.getResult() != null) {
            result = task.getResult();
            if (callback != null) {
                callback.run(result);
            }
        } else {
            result = null;
            if (callback != null) {
                callback.run(null);
                return null;
            }
        }
        return result;
    }

    public static final Object then$26(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        List<Emoji> emojiList;
        if (task.isCompleted() && task.getResult() != null) {
            emojiList = ((GreetEmojiList) task.getResult()).getEmojiList();
            Callback callback = (Callback) aContinuationS679S0100000_34.l0;
            if (callback != null) {
                callback.run(emojiList);
            }
        } else {
            Callback callback2 = (Callback) aContinuationS679S0100000_34.l0;
            emojiList = null;
            if (callback2 != null) {
                callback2.run(null);
                return null;
            }
        }
        return emojiList;
    }

    public static final Object then$27(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        if (task != null && task.isCompleted() && task.getResult() != null) {
            ((Function1) aContinuationS679S0100000_34.l0).invoke(task.getResult());
            return null;
        }
        ((Function1) aContinuationS679S0100000_34.l0).invoke(null);
        return null;
    }

    public static final Object then$4(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        CloneXEmojiRawData cloneXEmojiRawData;
        List<CloneXEmoji> allXEmojis;
        if (task != null && (cloneXEmojiRawData = (CloneXEmojiRawData) task.getResult()) != null && (allXEmojis = cloneXEmojiRawData.getAllXEmojis()) != null && !allXEmojis.isEmpty() && cloneXEmojiRawData != null) {
            C1743250vM8 c1743250vM8 = (C1743250vM8) aContinuationS679S0100000_34.l0;
            CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
            Long avatarVersion = cloneXEmojiRawData.getAvatarVersion();
            cloneXEmojiManager.getClass();
            if (CloneXEmojiManager.LIZJ(avatarVersion)) {
                IMLog.i("命中磁盘缓存");
                cloneXEmojiRawData.setState(CloneXDataState.NORMAL);
                c1743250vM8.LIZ.LIZ(cloneXEmojiRawData, c1743250vM8.LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        CloneXEmojiRawData cloneXEmojiRawData;
        List<CloneXEmoji> allXEmojis;
        if (task != null && (cloneXEmojiRawData = (CloneXEmojiRawData) task.getResult()) != null && (allXEmojis = cloneXEmojiRawData.getAllXEmojis()) != null && !allXEmojis.isEmpty()) {
            if (cloneXEmojiRawData != null) {
                C1743260vM9 c1743260vM9 = (C1743260vM9) aContinuationS679S0100000_34.l0;
                CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
                Long avatarVersion = cloneXEmojiRawData.getAvatarVersion();
                cloneXEmojiManager.getClass();
                if (!CloneXEmojiManager.LIZJ(avatarVersion)) {
                    new C1743240vM7(c1743260vM9.LIZ, c1743260vM9).LIZIZ();
                } else {
                    cloneXEmojiRawData.setState(CloneXDataState.NORMAL);
                    IMLog.i("EmoticonSourceManager", "加载本地仔仔表情缓存");
                    c1743260vM9.LIZ.LIZ(cloneXEmojiRawData, null);
                }
            }
        } else {
            new C1743240vM7(((C1743260vM9) aContinuationS679S0100000_34.l0).LIZ, (C1743260vM9) aContinuationS679S0100000_34.l0).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        EmojiResponse emojiResponse;
        boolean z;
        ((C1741500vJJ) aContinuationS679S0100000_34.l0).LIZ();
        if (task != null && task.isCompleted()) {
            emojiResponse = (EmojiResponse) task.getResult();
        } else {
            emojiResponse = null;
        }
        C1741820vJp c1741820vJp = new C1741820vJp();
        if (emojiResponse != null) {
            c1741820vJp.LIZJ = emojiResponse.status_msg;
            if (emojiResponse.status_code == 0) {
                z = true;
            } else {
                z = false;
            }
            c1741820vJp.LIZ = z;
            if (z) {
                SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                List<Emoji> listLJJLIIIJLJLI = emojiResponse.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI == null) {
                    listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
                }
                selfEmojiDataRepository.LIZ(2, c1741820vJp.LIZJ, listLJJLIIIJLJLI, c1741820vJp.LIZ);
            }
        }
        return c1741820vJp;
    }

    public static final Object then$11(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(task, "task");
        C1741820vJp c1741820vJp = (C1741820vJp) task.getResult();
        if (c1741820vJp == null) {
            c1741820vJp = new C1741820vJp();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteEmoji result = ");
        sb.append(c1741820vJp.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        if (c1741820vJp.LIZ) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = (Context) aContinuationS679S0100000_34.l0;
            if (TextUtils.isEmpty(c1741820vJp.LIZJ)) {
                string2 = ((Context) aContinuationS679S0100000_34.l0).getString(R.string.__res_0x7f112b00);
            } else {
                string2 = c1741820vJp.LIZJ;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, string2, null, null, 0, false, null, false, 252, null);
            return null;
        }
        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
        Context context2 = (Context) aContinuationS679S0100000_34.l0;
        if (TextUtils.isEmpty(c1741820vJp.LIZJ)) {
            string = ((Context) aContinuationS679S0100000_34.l0).getString(R.string.__res_0x7f112af5);
        } else {
            string = c1741820vJp.LIZJ;
        }
        DuxToastV2.makeShowSystemToast$default(duxToastV22, context2, string, null, null, 0, false, null, false, 252, null);
        return null;
    }

    public static final Object then$14(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        int size = ((SystemEmojiResManager) aContinuationS679S0100000_34.l0).LIZJ.size();
        int i = C404880FnP.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("systemEmojiLoadCallbacks size = ");
        sb.append(size);
        IMLog.i(StringBuilderCache.release(sb));
        int i2 = size - 1;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, size - i);
        if (iCoerceAtLeast <= i2) {
            while (true) {
                ((InterfaceC1743140vLx) CollectionsKt___CollectionsKt.elementAt(((SystemEmojiResManager) aContinuationS679S0100000_34.l0).LIZJ, i2)).LIZ();
                if (i2 == iCoerceAtLeast) {
                    break;
                }
                i2--;
            }
        }
        ((SystemEmojiResManager) aContinuationS679S0100000_34.l0).LIZJ.clear();
        return Unit.INSTANCE;
    }

    public static final Object then$16(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) throws Throwable {
        String secUid;
        IMUser fromUser;
        List<? extends Emoji> list = (List) task.getResult();
        if (list != null && (!list.isEmpty())) {
            ((BirthdayLogic) aContinuationS679S0100000_34.l0).bindEmojisInner(list);
        } else {
            ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
            SingleSessionInfo sessionInfo = ((BirthdayLogic) aContinuationS679S0100000_34.l0).getSessionInfo();
            if (sessionInfo != null && (fromUser = sessionInfo.getFromUser()) != null) {
                secUid = fromUser.getSecUid();
            } else {
                secUid = null;
            }
            Single singleObserveOn = Single.fromObservable(chatRoomApi.fetchMileStoneEmojiForSingle(secUid, String.valueOf(FastReplySituation.SituationTypeWish.ordinal()))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
            final BirthdayLogic birthdayLogic = (BirthdayLogic) aContinuationS679S0100000_34.l0;
            singleObserveOn.subscribe(new SingleObserver<GreetEmojiList>() { // from class: X.0uZC
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(GreetEmojiList greetEmojiList) {
                    GreetEmojiList response = greetEmojiList;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.getEmojiList() != null && (!r0.isEmpty())) {
                        List<Emoji> emojiList = response.getEmojiList();
                        if (emojiList != null) {
                            Iterator<T> it = emojiList.iterator();
                            while (it.hasNext()) {
                                ((Emoji) it.next()).setLogPb(response.getLogPb());
                            }
                        }
                        birthdayLogic.bindEmojisInner(response.getEmojiList());
                        Task.call(new ACallableS127S0200000_34(birthdayLogic, response, 8), ThreadPoolHelper.getIOExecutor());
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object then$22(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isCompleted() && result.getResult() != null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstLoadMessage older message count: ");
            sb.append(((List) result.getResult()).size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            List list = (List) result.getResult();
            int size = list.size() % ((ChatContentViewModel) aContinuationS679S0100000_34.l0).p;
            int size2 = list.size();
            ChatContentViewModel chatContentViewModel = (ChatContentViewModel) aContinuationS679S0100000_34.l0;
            int i = chatContentViewModel.p;
            if (size2 / i >= 1) {
                size += i;
            }
            chatContentViewModel.el1().LJ(size);
            ((ChatContentViewModel) aContinuationS679S0100000_34.l0).f10606t = true;
        } else {
            IMLog2.LJIIJ(IMModuleTag.GROUP_COLLECT, "firstLoadMessage older message empty", null);
            ((ChatContentViewModel) aContinuationS679S0100000_34.l0).fl1(new ArrayList(), true);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$24(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((WorkBenchConversationViewModel) aContinuationS679S0100000_34.l0).Yk1().setValue(task.getResult());
            ((C1AZ8) ((WorkBenchConversationViewModel) aContinuationS679S0100000_34.l0).c.getValue()).LIZJ = ((WorkBenchConversationViewModel) aContinuationS679S0100000_34.l0).bl1().LIZJ;
            ((C1AZ8) ((WorkBenchConversationViewModel) aContinuationS679S0100000_34.l0).c.getValue()).LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$28(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        long jLongValue;
        C1744910vOo c1744910vOo = (C1744910vOo) task.getResult();
        if (c1744910vOo != null && !TextUtils.isEmpty(c1744910vOo.LIZ)) {
            String str = c1744910vOo.LIZ;
            Intrinsics.checkNotNull(str);
            C527190KfC.LIZLLL(str, (InterfaceC558330LoK) aContinuationS679S0100000_34.l0);
            return null;
        }
        Intrinsics.checkNotNull(c1744910vOo);
        if (!TextUtils.isEmpty(c1744910vOo.LIZIZ)) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), c1744910vOo.LIZIZ, 12);
        }
        InterfaceC558330LoK interfaceC558330LoK = (InterfaceC558330LoK) aContinuationS679S0100000_34.l0;
        if (interfaceC558330LoK == null) {
            return null;
        }
        C558610Lom c558610Lom = new C558610Lom(2);
        Long l = c1744910vOo.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -4;
        }
        c558610Lom.LIZ(jLongValue);
        String str2 = c1744910vOo.LIZIZ;
        C558620Lon c558620Lon = c558610Lom.LIZ;
        c558620Lon.LIZJ = str2;
        c558620Lon.LIZLLL = "uploadImageByUri3";
        interfaceC558330LoK.LIZJ(c558620Lon);
        return null;
    }

    public static final Object then$3(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        CloneXEmojiRawData cloneXEmojiRawData;
        List<CloneXEmoji> allXEmojis;
        if (task != null && (cloneXEmojiRawData = (CloneXEmojiRawData) task.getResult()) != null && (allXEmojis = cloneXEmojiRawData.getAllXEmojis()) != null && !allXEmojis.isEmpty()) {
            if (cloneXEmojiRawData != null) {
                C1743250vM8 c1743250vM8 = (C1743250vM8) aContinuationS679S0100000_34.l0;
                CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
                Long avatarVersion = cloneXEmojiRawData.getAvatarVersion();
                cloneXEmojiManager.getClass();
                if (!CloneXEmojiManager.LIZJ(avatarVersion)) {
                    IMLog.i("version版本不一致，尝试进行网络请求");
                    AbstractC1743300vMD<CloneXMultiEmojiRawData> abstractC1743300vMD = c1743250vM8.LIZLLL;
                    if (abstractC1743300vMD != null) {
                        abstractC1743300vMD.LIZIZ();
                    }
                } else {
                    IMLog.i("命中磁盘缓存");
                    cloneXEmojiRawData.setState(CloneXDataState.NORMAL);
                    c1743250vM8.LIZ.LIZ(cloneXEmojiRawData, c1743250vM8.LIZIZ);
                }
            }
        } else {
            IMLog.i("磁盘缓存无数据，进行网络请求");
            AbstractC1743300vMD<CloneXMultiEmojiRawData> abstractC1743300vMD2 = ((C1743250vM8) aContinuationS679S0100000_34.l0).LIZLLL;
            if (abstractC1743300vMD2 != null) {
                abstractC1743300vMD2.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS679S0100000_34 aContinuationS679S0100000_34, Task task) {
        CloneXEmojiResponse selfCloneXSelfEmojiData;
        C1743260vM9 c1743260vM9;
        ResourcesListAggregationResponse resourcesListAggregationResponse = (ResourcesListAggregationResponse) task.getResult();
        if (resourcesListAggregationResponse != null && (selfCloneXSelfEmojiData = resourcesListAggregationResponse.getSelfCloneXSelfEmojiData()) != null) {
            final C1743240vM7 c1743240vM7 = (C1743240vM7) aContinuationS679S0100000_34.l0;
            int iLJJLJLI = selfCloneXSelfEmojiData.LJJLJLI();
            if (iLJJLJLI != 0) {
                if (iLJJLJLI != 2) {
                    if (iLJJLJLI != 3) {
                        if (iLJJLJLI != 4) {
                            c1743240vM7.LJFF();
                        } else if (((Boolean) ABImEmojiBadApiOpt.LIZ.getValue()).booleanValue()) {
                            CloneXEmojiRawData cloneXEmojiRawData = (CloneXEmojiRawData) c1743240vM7.LIZ.LJ(null);
                            c1743240vM7.LIZJ = State.READY;
                            if (cloneXEmojiRawData != null) {
                                CloneXEmojiRawData cloneXEmojiRawDataLIZ = C1743310vME.LIZ(cloneXEmojiRawData);
                                cloneXEmojiRawDataLIZ.setState(CloneXDataState.NORMAL);
                                c1743240vM7.LIZ.LIZ(cloneXEmojiRawDataLIZ, null);
                                return selfCloneXSelfEmojiData;
                            }
                            AbstractC1743300vMD<CloneXEmojiRawData> abstractC1743300vMD = c1743240vM7.LIZIZ;
                            if ((abstractC1743300vMD instanceof C1743260vM9) && (c1743260vM9 = (C1743260vM9) abstractC1743300vMD) != null) {
                                Task.callInBackground(new ACallableS421S0100000_34(c1743260vM9, 2)).continueWith(new AContinuationS314S0200000_34(c1743260vM9, new Runnable() { // from class: X.0vMM
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1743240vM7.LIZLLL(null);
                                    }
                                }, 1), Task.UI_THREAD_EXECUTOR);
                                return selfCloneXSelfEmojiData;
                            }
                        } else {
                            c1743240vM7.LJI(selfCloneXSelfEmojiData);
                            return selfCloneXSelfEmojiData;
                        }
                        return selfCloneXSelfEmojiData;
                    }
                    c1743240vM7.getClass();
                    CloneXEmojiRawData cloneXEmojiRawDataLIZIZ = C1743270vMA.LIZIZ(selfCloneXSelfEmojiData);
                    CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
                    Long avatarVersion = cloneXEmojiRawDataLIZIZ.getAvatarVersion();
                    cloneXEmojiManager.getClass();
                    if (!CloneXEmojiManager.LIZJ(avatarVersion)) {
                        IMLog.i("version版本不一致，重试中");
                        c1743240vM7.LJFF();
                        return selfCloneXSelfEmojiData;
                    }
                    c1743240vM7.LIZ.LIZ(cloneXEmojiRawDataLIZIZ, null);
                    c1743240vM7.LJFF();
                    return selfCloneXSelfEmojiData;
                }
                c1743240vM7.LJ("user have no cloneX");
                return selfCloneXSelfEmojiData;
            }
            c1743240vM7.LJI(selfCloneXSelfEmojiData);
            return selfCloneXSelfEmojiData;
        }
        ((C1743240vM7) aContinuationS679S0100000_34.l0).LJ(task.getError().getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$5(Y.AContinuationS679S0100000_34 r15, bolts.Task r16) {
        /*
            java.lang.Object r0 = r16.getResult()
            com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse r0 = (com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse) r0
            r2 = 0
            if (r0 == 0) goto Le2
            com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiResponse r9 = r0.getMultiCloneXSelfEmojiData()
            if (r9 == 0) goto Le2
            java.lang.Object r5 = r15.l0
            X.0vM6 r5 = (X.C1743230vM6) r5
            int r3 = r9.LJJLJLI()
            java.lang.String r8 = "version版本不一致，重试中"
            r7 = 0
            r4 = 1
            r1 = 4
            if (r3 == 0) goto L2a
            r0 = 2
            if (r3 == r0) goto Ldc
            r0 = 3
            if (r3 == r0) goto Lb4
            if (r3 == r1) goto L2a
            r5.LJFF()
        L29:
            return r9
        L2a:
            r5.getClass()
            com.ss.android.ugc.aweme.emoji.clonex.fetcher.State r0 = com.ss.android.ugc.aweme.emoji.clonex.fetcher.State.READY
            r5.LIZLLL = r0
            java.lang.String r0 = "MultipleCloneXNetFetcher 请求成功"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            int r0 = r9.LJJLJLI()
            java.lang.String r3 = "multi_clone_x_emoji_fetch"
            if (r0 != r1) goto L84
            X.0vMF<T> r1 = r5.LIZ
            java.lang.String r0 = r5.LIZJ
            java.lang.Object r0 = r1.LJ(r0)
            com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData r0 = (com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData) r0
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData r10 = new com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData
            java.util.List r11 = r0.getAllXEmojis()
            java.lang.String r12 = r0.getETag()
            com.ss.android.ugc.aweme.base.model.UrlModel r13 = r0.getIconUrl()
            java.lang.Integer r14 = r0.getTotalCount()
            java.lang.Long r15 = r0.getAvatarVersion()
            java.lang.Long r16 = r0.getOtherAvatarVersion()
            r10.<init>(r11, r12, r13, r14, r15, r16)
            com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState r0 = com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState.NORMAL
            r10.setState(r0)
            X.0vMF<T> r1 = r5.LIZ
            java.lang.String r0 = r5.LIZJ
            r1.LIZ(r10, r0)
            X.0vJJ r0 = r5.LJII
            if (r0 == 0) goto L7e
            r0.LIZIZ(r3, r2, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L29
        L7e:
            java.lang.String r0 = "cache is empty"
            r5.LJ(r0)
            return r9
        L84:
            com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData r6 = X.C1743270vMA.LIZJ(r9)
            com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager r1 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.a
            java.lang.Long r0 = r6.getAvatarVersion()
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.LIZJ(r0)
            if (r0 != 0) goto L9e
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r8)
            r5.LJFF()
            return r9
        L9e:
            X.0vMF<T> r1 = r5.LIZ
            java.lang.String r0 = r5.LIZJ
            r1.LIZ(r6, r0)
            X.0vMD<com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData> r0 = r5.LIZIZ
            r0.LIZ(r6)
            r5.LJFF = r7
            X.0vJJ r0 = r5.LJII
            if (r0 == 0) goto L29
            r0.LIZIZ(r3, r2, r4)
            return r9
        Lb4:
            r5.getClass()
            com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData r2 = X.C1743270vMA.LIZJ(r9)
            com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager r1 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.a
            java.lang.Long r0 = r2.getAvatarVersion()
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.LIZJ(r0)
            if (r0 != 0) goto Ld1
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r8)
            r5.LJFF()
            return r9
        Ld1:
            X.0vMF<T> r1 = r5.LIZ
            java.lang.String r0 = r5.LIZJ
            r1.LIZ(r2, r0)
            r5.LJFF()
            return r9
        Ldc:
            java.lang.String r0 = "user have no cloneX"
            r5.LJ(r0)
            return r9
        Le2:
            java.lang.Object r1 = r15.l0
            X.0vM6 r1 = (X.C1743230vM6) r1
            java.lang.Exception r0 = r16.getError()
            if (r0 == 0) goto Lf0
            java.lang.String r2 = r0.getMessage()
        Lf0:
            r1.LJ(r2)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS679S0100000_34.then$5(Y.AContinuationS679S0100000_34, bolts.Task):java.lang.Object");
    }
}

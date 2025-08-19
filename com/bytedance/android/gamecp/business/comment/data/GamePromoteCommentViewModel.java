package com.bytedance.android.gamecp.business.comment.data;

import X.C0A26;
import X.C12CK;
import X.C1478570oTE;
import X.C1606420rnR;
import X.C19546011Sl;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19613911hm;
import X.C19616611iD;
import X.C19616711iE;
import X.C19759412Cn;
import X.C2470109fM;
import X.C2531909pK;
import X.C2532409pP;
import X.C2542209qz;
import X.C2542509r2;
import X.C2546809rj;
import X.C826900WPd;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AActionS599S0100000_39;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.BaseGamePromoteDetailViewModel;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes35.dex */
public final class GamePromoteCommentViewModel extends BaseGamePromoteDetailViewModel {
    public static final /* synthetic */ KProperty<Object>[] N;
    public C2532409pP A;
    public C2542509r2 B;
    public C2470109fM C;
    public List<String> D;
    public C2542209qz E;
    public Double F;
    public String G;
    public Boolean H;
    public C19546011Sl I;

    /* renamed from: J, reason: collision with root package name */
    public String f5384J;
    public String K;
    public String L;
    public boolean M;
    public int e;
    public boolean f;
    public GameCpInfo g;
    public String h = "";
    public final C951570alE i = C1606420rnR.LIZ(this, Double.valueOf(0.0d), AFLambdaS390S0000000_32.get$arr$(332));
    public String j = "";
    public FragmentManager k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f5385m;
    public CommentDetail n;
    public ArrayList<CommentDetail> o;
    public final C951570alE p;
    public List<C2546809rj> q;
    public C2546809rj r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5386t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public String x;
    public final C951570alE y;
    public String z;

    public final InterfaceC1162204Zt<Integer> bl1() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, N[2]);
    }

    public final InterfaceC1162204Zt<String> cl1() {
        return (InterfaceC1162204Zt) this.w.LIZ(this, N[7]);
    }

    public final InterfaceC1162204Zt<Double> dl1() {
        return (InterfaceC1162204Zt) this.i.LIZ(this, N[0]);
    }

    public final InterfaceC1162204Zt<Boolean> el1() {
        return (InterfaceC1162204Zt) this.y.LIZ(this, N[8]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "scoreOnly", "getScoreOnly()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "imageList", "getImageList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "commentUpdateEvent", "getCommentUpdateEvent()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "likeCommentId", "getLikeCommentId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "deleteReplyId", "getDeleteReplyId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "deleteReplyCommentId", "getDeleteReplyCommentId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "actionType", "getActionType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "scoreGuidePrompt", "getScoreGuidePrompt()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GamePromoteCommentViewModel.class, "showEntrance", "getShowEntrance()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        N = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public GamePromoteCommentViewModel() {
        String string;
        String ownerUserId;
        C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        this.l = (roomLIZJ == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null) ? "" : ownerUserId;
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        this.f5385m = (roomLIZJ2 == null || (string = Long.valueOf(roomLIZJ2.getId()).toString()) == null) ? "" : string;
        this.o = new ArrayList<>();
        this.p = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.q = new ArrayList();
        this.s = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.f5386t = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.u = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.x = "";
        this.y = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
        this.z = "";
        this.G = "";
        this.f5384J = "0";
        this.K = "";
        this.L = "";
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19616711iE.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 17), 9), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(77), 9));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
        Disposable disposableSubscribe2 = C1478570oTE.LIZ().LIZJ(C19616611iD.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 18), 9), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(78), 9));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        Zk1(disposableSubscribe2);
    }

    public final void jl1(CommentEntranceInfo commentEntranceInfo) {
        String str;
        String str2;
        String str3;
        C2532409pP c2532409pP;
        C2542509r2 c2542509r2;
        C2470109fM c2470109fM;
        List<String> list;
        EvaluationInfo evaluationInfo;
        String string;
        boolean zBooleanValue;
        Boolean bool;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1 = cl1();
        String str4 = "";
        if (commentEntranceInfo == null || (str = commentEntranceInfo.a) == null) {
            str = "";
        }
        interfaceC1162204ZtCl1.setValue(str);
        if (commentEntranceInfo == null || (str2 = commentEntranceInfo.b) == null) {
            str2 = "";
        }
        this.x = str2;
        if (!isCleared()) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1 = el1();
            if (commentEntranceInfo != null && (bool = commentEntranceInfo.c) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            interfaceC1162204ZtEl1.setValue(Boolean.valueOf(zBooleanValue));
        }
        if (commentEntranceInfo == null || (str3 = commentEntranceInfo.d) == null) {
            str3 = "";
        }
        this.z = str3;
        C2542209qz c2542209qz = null;
        if (commentEntranceInfo != null) {
            c2532409pP = commentEntranceInfo.e;
        } else {
            c2532409pP = null;
        }
        this.A = c2532409pP;
        if (commentEntranceInfo != null) {
            c2542509r2 = commentEntranceInfo.f;
        } else {
            c2542509r2 = null;
        }
        this.B = c2542509r2;
        if (commentEntranceInfo != null) {
            c2470109fM = commentEntranceInfo.g;
        } else {
            c2470109fM = null;
        }
        this.C = c2470109fM;
        if (commentEntranceInfo != null) {
            list = commentEntranceInfo.h;
        } else {
            list = null;
        }
        this.D = list;
        if (commentEntranceInfo != null) {
            c2542209qz = commentEntranceInfo.i;
        }
        this.E = c2542209qz;
        if (commentEntranceInfo != null && (evaluationInfo = commentEntranceInfo.j) != null && (string = Long.valueOf(evaluationInfo.a).toString()) != null) {
            str4 = string;
        }
        this.j = str4;
    }

    public final void al1(String str, Function0<Unit> callback) {
        Observable<C19759412Cn<Unit>> observableDeleteEvaluation;
        Observable<C19759412Cn<Unit>> observableObserveOn;
        Observable<C19759412Cn<Unit>> observableDoOnSubscribe;
        Observable<C19759412Cn<Unit>> observableDoFinally;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.M && (observableDeleteEvaluation = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).deleteEvaluation(str)) != null && (observableObserveOn = observableDeleteEvaluation.observeOn(AndroidSchedulers.mainThread())) != null && (observableDoOnSubscribe = observableObserveOn.doOnSubscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 19), 9))) != null && (observableDoFinally = observableDoOnSubscribe.doFinally(new AActionS599S0100000_39(this, 0))) != null && (disposableSubscribe = observableDoFinally.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS903S0100000_19(callback, (Function0<? extends ArrayList<C0A26>>) 11), 9), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(79), 9))) != null) {
            Zk1(disposableSubscribe);
        }
    }

    public final void hl1(Context context, String str, String str2, String str3, Long l, String str4, String str5, String str6, Function1<? super String, Unit> callback) {
        Observable<C19759412Cn<C2531909pK>> observableObserveOn;
        Observable<C19759412Cn<C2531909pK>> observableDoFinally;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!HostProxy.getHostService().getUserService().user().isLogin()) {
            HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(C19613911hm.LIZIZ, C19613911hm.LIZ);
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119881), 0);
            return;
        }
        if (this.M) {
            return;
        }
        this.M = true;
        HashMap map = new HashMap();
        map.put("game_id", String.valueOf(str));
        map.put(MiPushMessage.KEY_CONTENT, String.valueOf(str2));
        map.put("eval_id", String.valueOf(str3));
        map.put("layer", String.valueOf(l));
        if (!TextUtils.isEmpty(str4)) {
            map.put("reply_to_comment_id", String.valueOf(str4));
        }
        if (!TextUtils.isEmpty(str5)) {
            map.put("reply_to_user_id", String.valueOf(str5));
        }
        if (!TextUtils.isEmpty(str6)) {
            map.put("reply_to_reply_id", String.valueOf(str6));
        }
        Observable<C19759412Cn<C2531909pK>> observableMakeReply = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).makeReply(map);
        if (observableMakeReply != null && (observableObserveOn = observableMakeReply.observeOn(AndroidSchedulers.mainThread())) != null && (observableDoFinally = observableObserveOn.doFinally(new AActionS599S0100000_39(this, 1))) != null && (disposableSubscribe = observableDoFinally.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, (Function1<? super String, Unit>) 20), 9), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, (Function1<? super String, Unit>) 21), 9))) != null) {
            Zk1(disposableSubscribe);
        }
    }

    public final void fl1(Context context, final int i, final String str, Integer num, final Integer num2, final Long l, String str2, String str3, final Function2 onSuccess) {
        Observable<C19759412Cn<Unit>> observableObserveOn;
        Observable<C19759412Cn<Unit>> observableDoFinally;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (!HostProxy.getHostService().getUserService().user().isLogin()) {
            HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(C19613911hm.LIZIZ, C19613911hm.LIZ);
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11987f), 0);
            return;
        }
        if (this.M) {
            return;
        }
        this.M = true;
        HashMap map = new HashMap();
        map.put("eval_id", String.valueOf(str));
        map.put("game_id", String.valueOf(this.h));
        map.put("relation_type", String.valueOf(num));
        map.put("action_type", String.valueOf(num2));
        if (l != null && ((int) l.longValue()) != 0) {
            map.put("layer", String.valueOf(l));
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("comment_id", String.valueOf(str2));
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("parent_id", String.valueOf(str3));
        }
        Observable<C19759412Cn<Unit>> observableLikeCommentRequest = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).likeCommentRequest(map);
        if (observableLikeCommentRequest != null && (observableObserveOn = observableLikeCommentRequest.observeOn(AndroidSchedulers.mainThread())) != null && (observableDoFinally = observableObserveOn.doFinally(new AActionS599S0100000_39(this, 2))) != null && (disposableSubscribe = observableDoFinally.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<Unit>, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel$requestLikeAction$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<Unit> c19759412Cn) {
                Long l2;
                GameCPLogger.LIZ("GamePromoteCommentViewModel", "likeCommentRequest succ");
                onSuccess.invoke(Integer.valueOf(i), num2);
                String str4 = str;
                if (str4 != null && ((l2 = l) == null || ((int) l2.longValue()) == 0)) {
                    GamePromoteCommentViewModel gamePromoteCommentViewModel = this;
                    Integer num3 = num2;
                    C951570alE c951570alE = gamePromoteCommentViewModel.s;
                    KProperty<?>[] kPropertyArr = GamePromoteCommentViewModel.N;
                    ((InterfaceC1162304Zu) c951570alE.LIZ(gamePromoteCommentViewModel, kPropertyArr[3])).setValue(str4);
                    if (num3 != null) {
                        num3.intValue();
                        ((InterfaceC1162304Zu) gamePromoteCommentViewModel.v.LIZ(gamePromoteCommentViewModel, kPropertyArr[6])).setValue(num3);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 9), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(80), 9))) != null) {
            Zk1(disposableSubscribe);
        }
    }
}

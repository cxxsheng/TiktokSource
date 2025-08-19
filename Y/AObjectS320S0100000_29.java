package Y;

import X.C0LWJ;
import X.C103N;
import X.C103O;
import X.C1351240l9r;
import X.C1363030lSs;
import X.C20970916vA;
import X.C20971016vB;
import X.InterfaceC1370680lfD;
import X.InterfaceC1659530tB6;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserAddMateViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.effectmanager.FetchModelType;
import com.ss.ugc.aweme.MateRelationStructData;
import io.reactivex.ObservableEmitter;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public class AObjectS320S0100000_29 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$10(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        return null;
    }

    public AObjectS320S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$14(AObjectS320S0100000_29 aObjectS320S0100000_29, Object response) {
        ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS320S0100000_29.l0;
        Intrinsics.checkNotNullParameter(response, "response");
        observableEmitter.onNext(response);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObjectS320S0100000_29.l0;
        int i = C1351240l9r.S;
        c1351240l9r.back();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        ((View) aObjectS320S0100000_29.l0).setVisibility(8);
        return null;
    }

    public static final Object invoke$5(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        ((C0LWJ) obj).LIZ = ((Face2FaceFollowUserBlock) aObjectS320S0100000_29.l0).a.getLifeCycleOwner();
        return null;
    }

    public static final Object invoke$1(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        ((C1351240l9r) aObjectS320S0100000_29.l0).e.setVisibility(((Integer) obj).intValue());
        return null;
    }

    public static final Object invoke$11(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        ((C20970916vA) aObjectS320S0100000_29.l0).r.setValue(Long.valueOf(((Long) obj).longValue()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS320S0100000_29 aObjectS320S0100000_29, Object it) {
        C20970916vA c20970916vA = (C20970916vA) aObjectS320S0100000_29.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        c20970916vA.s.setValue(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        ((C20971016vB) aObjectS320S0100000_29.l0).r.setValue(Long.valueOf(((Long) obj).longValue()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        ((C1351240l9r) aObjectS320S0100000_29.l0).p.setVisibility(((Integer) obj).intValue());
        return null;
    }

    public static final Object invoke$0(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        C103O result = (C103O) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ListIterator<C103N> listIterator = result.LIZ.listIterator();
        while (listIterator.hasNext()) {
            C103N next = listIterator.next();
            if (!next.LIZIZ) {
                ((InterfaceC1659530tB6) aObjectS320S0100000_29.l0).feedDataContext().LJIILIIL(next.LIZ, "none");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        int i = C1363030lSs.LIZ[((LiveWindowEvent) obj).ordinal()];
        if (i != 1) {
            if (i == 2) {
                AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aObjectS320S0100000_29.l0;
                appbrandLiveWindow.getClass();
                final String str = "click";
                appbrandLiveWindow.LJFF(new InterfaceC1370680lfD() { // from class: X.0lSt
                    @Override // X.InterfaceC1370680lfD
                    public final void onEvent(JSONObject jSONObject) throws JSONException {
                        try {
                            jSONObject.put("act_type", str);
                            C485620IuL.LJII("mp_user_little_windows_act", jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "lambda$reportWindowsActEvent$9", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                });
                return null;
            }
            return null;
        }
        AppbrandLiveWindow appbrandLiveWindow2 = (AppbrandLiveWindow) aObjectS320S0100000_29.l0;
        appbrandLiveWindow2.getClass();
        final String str2 = "slide";
        appbrandLiveWindow2.LJFF(new InterfaceC1370680lfD() { // from class: X.0lSt
            @Override // X.InterfaceC1370680lfD
            public final void onEvent(JSONObject jSONObject) throws JSONException {
                try {
                    jSONObject.put("act_type", str2);
                    C485620IuL.LJII("mp_user_little_windows_act", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "lambda$reportWindowsActEvent$9", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        return null;
    }

    public static final Object invoke$8(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errorDesc", Log.getStackTraceString((Exception) aObjectS320S0100000_29.l0));
            jSONObject.put("zip_model", FetchModelType.ORIGIN.getValue());
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.AVEnv$2", "lambda$onModelDownloadError$2", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$9(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errorDesc", Log.getStackTraceString((Exception) aObjectS320S0100000_29.l0));
            jSONObject.put("zip_model", FetchModelType.ORIGIN.getValue());
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.AVEnv$2", "lambda$onModelNotFound$3", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$6(AObjectS320S0100000_29 aObjectS320S0100000_29, Object obj) {
        MateRelationStructData mateRelation;
        Object next;
        User user;
        String uid;
        User user2;
        C103O result = (C103O) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        List<C103N> list = result.LIZ;
        if (list != null) {
            F2FUserAddMateViewHolder f2FUserAddMateViewHolder = (F2FUserAddMateViewHolder) aObjectS320S0100000_29.l0;
            Iterator<T> it = list.iterator();
            while (true) {
                mateRelation = null;
                if (it.hasNext()) {
                    next = it.next();
                    String str = ((C103N) next).LIZ;
                    Face2FaceUser face2FaceUser = f2FUserAddMateViewHolder.a;
                    if (face2FaceUser != null && (user2 = face2FaceUser.user) != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(str, uid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C103N c103n = (C103N) next;
            if (c103n != null) {
                F2FUserAddMateViewHolder f2FUserAddMateViewHolder2 = (F2FUserAddMateViewHolder) aObjectS320S0100000_29.l0;
                User user3 = c103n.LJ;
                if (user3 != null) {
                    mateRelation = user3.getMateRelation();
                }
                Face2FaceUser face2FaceUser2 = f2FUserAddMateViewHolder2.a;
                if (face2FaceUser2 != null && (user = face2FaceUser2.user) != null) {
                    user.setMateRelation(mateRelation);
                }
                f2FUserAddMateViewHolder2.p2();
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS320S0100000_29(FragmentActivity fragmentActivity, Aweme aweme, int i) {
        this.$t = i;
        this.l0 = fragmentActivity;
    }
}

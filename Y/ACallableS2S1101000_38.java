package Y;

import X.C108W;
import X.C115G;
import X.C1678780tg9;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.anchor.api.AnchorApi;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorSearchResponse;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ACallableS2S1101000_38 implements Callable {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS2S1101000_38 aCallableS2S1101000_38) throws ExecutionException, InterruptedException {
        IRetrofit iRetrofit = AnchorApi.LIZ;
        int i = ((C108W) aCallableS2S1101000_38.l1).a;
        String keyword = aCallableS2S1101000_38.s0;
        int i2 = aCallableS2S1101000_38.i2;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        AnchorSearchResponse anchorSearchResponse = ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getAnchorSearchResponse(i, keyword, i2, 20).get();
        Intrinsics.checkNotNullExpressionValue(anchorSearchResponse, "get(...)");
        return anchorSearchResponse;
    }

    public static final Object call$1(ACallableS2S1101000_38 aCallableS2S1101000_38) throws JSONException {
        LocalBasicUserStorage localBasicUserStorage = LocalBasicUserStorage.LIZ;
        final String secUid = aCallableS2S1101000_38.s0;
        final int i = aCallableS2S1101000_38.i2;
        SceneType sceneType = (SceneType) aCallableS2S1101000_38.l1;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        try {
            LocalBasicUserStorage.LJII(sceneType, new Function1<List<LocalBasicUser>, Unit>() { // from class: com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage$updateFollowStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<LocalBasicUser> list) {
                    List<LocalBasicUser> userList = list;
                    Intrinsics.checkNotNullParameter(userList, "userList");
                    String str = secUid;
                    int i2 = i;
                    for (LocalBasicUser localBasicUser : userList) {
                        if (TextUtils.equals(localBasicUser.getSecUid(), str)) {
                            localBasicUser.setFollowStatus(i2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "ufolsta", "java/lang/Throwable", ProfileManager.VERSION);
            C1678780tg9.LIZIZ(sceneType.getValue(), 11, th.getMessage(), null);
            C1678780tg9.LIZ("LocalBasicUserDatabaseUpdate", 11, th.getMessage(), 1, 0, 0, th);
        }
        if (C115G.LIZ[sceneType.ordinal()] == 1) {
            LocalBasicUserStorage.LJI().LIZ(i, secUid);
            ALog.i("LocalBasicUserDatabaseOperate", "finish to update user follow status.");
            return Unit.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public ACallableS2S1101000_38(Object obj, String str, int i, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.s0 = str;
        this.i2 = i;
    }
}

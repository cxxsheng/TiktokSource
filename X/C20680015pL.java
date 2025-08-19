package X;

import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.ShareGenerateCommandApi;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.15pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20680015pL {
    public final Context LIZ;
    public final ShareGenerateCommandApi LIZIZ = (ShareGenerateCommandApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(ShareGenerateCommandApi.class);

    public C20680015pL(Context context) {
        this.LIZ = context;
    }

    public final Maybe<Command> LIZ(String str, int i, String str2, String str3) {
        String str4;
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            DmtToast.makeNegativeToast(this.LIZ, R.string.network_unavailable).show();
            return C1629670sOw.a;
        }
        if (!str3.equals("copy") && !str3.equals("copy_code")) {
            if (!str3.equals("share_publish_video") && !str3.equals("share_video")) {
                str4 = "";
            } else {
                str4 = "auto";
            }
        } else {
            str4 = "un_auto";
        }
        return this.LIZIZ.getCommand(str, i, str2, str4, "", null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS129S0100000_42(this, 113)).LJIIIZ();
    }
}

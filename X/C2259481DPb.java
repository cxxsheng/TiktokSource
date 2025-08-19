package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.utils.MusicBaseUtil;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.internal.ALambdaS158S0110000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259481DPb {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!IMusicExternalServiceKt.LIZ().LJI().isLogin()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(MusicBuzModel musicModel, Activity activity) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (musicModel.getCollectionType() == MusicBuzModel.CollectionType.COLLECTED || MusicBaseUtil.LIZ(musicModel, activity, true, false)) {
            return true;
        }
        return false;
    }

    public static void LJ(Context context, boolean z) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (z) {
            i = R.string.__res_0x7f1115c4;
        } else {
            i = R.string.__res_0x7f110fa2;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        IMusicExternalServiceKt.LIZ().LIZJ().LIZIZ(context, string);
    }

    public static void LIZJ(final MusicBuzModel musicModel, final int i, final InterfaceC2259511DPe interfaceC2259511DPe) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        ICollectMusicManager iCollectMusicManagerLJ = C1234190i74.LIZ.LJ();
        String mid = musicModel.getMusic().getMid();
        if (mid == null) {
            mid = "";
        }
        iCollectMusicManagerLJ.LJIILIIL(mid, i, new InterfaceC538910Ky6() { // from class: X.1DPc
            @Override // X.InterfaceC538910Ky6
            public final void onSuccess(boolean z) {
                MusicBuzModel.CollectionType collectionType;
                MusicBuzModel musicBuzModel = musicModel;
                if (i == 1) {
                    collectionType = MusicBuzModel.CollectionType.COLLECTED;
                } else {
                    collectionType = MusicBuzModel.CollectionType.NOT_COLLECTED;
                }
                musicBuzModel.setCollectionType(collectionType);
                InterfaceC2259511DPe interfaceC2259511DPe2 = interfaceC2259511DPe;
                if (interfaceC2259511DPe2 != null) {
                    interfaceC2259511DPe2.LIZIZ(musicModel);
                }
            }

            @Override // X.InterfaceC538910Ky6
            public final void LIZ(Throwable throwable, boolean z) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                InterfaceC2259511DPe interfaceC2259511DPe2 = interfaceC2259511DPe;
                if (interfaceC2259511DPe2 != null) {
                    interfaceC2259511DPe2.LIZ(musicModel, throwable);
                }
            }
        });
    }

    public static void LIZLLL(Context context, boolean z, Throwable throwable) {
        String errorMsg;
        ApiServerException apiServerException;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALambdaS158S0110000_48 aLambdaS158S0110000_48 = new ALambdaS158S0110000_48(context, z, 2);
        if (!(throwable instanceof ApiServerException) || (apiServerException = (ApiServerException) throwable) == null || apiServerException.getErrorCode() != 3007005 || (errorMsg = apiServerException.getErrorMsg()) == null || errorMsg.length() == 0 || errorMsg == null) {
            errorMsg = (String) aLambdaS158S0110000_48.invoke();
        }
        IMusicExternalServiceKt.LIZ().LIZJ().LIZ(context, errorMsg);
    }
}

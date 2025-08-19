package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListRequest;
import com.ss.android.ugc.aweme.choosemusic.list.MusicWrapperActivityV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258941DMz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Fragment fragment, MusicListRequest request) {
        String creationId;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(request, "request");
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        String enterFrom = request.getEnterFrom();
        ChooseMusicRequest chooseMusicRequest = request.getChooseMusicRequest();
        String enterFrom2 = null;
        if (chooseMusicRequest != null) {
            creationId = chooseMusicRequest.getCreationId();
        } else {
            creationId = null;
        }
        String musicClassId = request.getMusicClassId();
        String musicClassName = request.getMusicClassName();
        ChooseMusicRequest chooseMusicRequest2 = request.getChooseMusicRequest();
        if (chooseMusicRequest2 != null) {
            enterFrom2 = chooseMusicRequest2.getEnterFrom();
        }
        c1dnwLJFF.LJJIIZ(enterFrom, creationId, musicClassId, musicClassName, enterFrom2);
        Intent intent = new Intent(fragment.getContext(), (Class<?>) MusicWrapperActivityV2.class);
        intent.putExtra(MusicListRequest.class.getName(), request);
        fragment.startActivityForResult(intent, 111);
    }

    public static void LIZ(int i, int i2, Intent intent, Function2 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (intent == null) {
            result.invoke(Boolean.FALSE, null);
            return;
        }
        if (i == 111 && i2 == -1) {
            Serializable serializableExtra = intent.getSerializableExtra(MusicPassThroughResult.class.getName());
            if (serializableExtra instanceof MusicPassThroughResult) {
                result.invoke(Boolean.TRUE, serializableExtra);
                return;
            } else {
                result.invoke(Boolean.FALSE, null);
                return;
            }
        }
        result.invoke(Boolean.FALSE, null);
    }
}

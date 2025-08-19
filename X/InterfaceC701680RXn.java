package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0RXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC701680RXn {
    void clearCheckPoint();

    AwemeDraft getCheckPointDraftImmediately();

    RecordScene getCheckPointRecordSceneImmediately();

    boolean getIsRestoringAndClear();

    boolean getNeedRestore();

    boolean getNeedRestoreImmediately();

    void saveCheckPoint(VideoPublishEditModel videoPublishEditModel, String str, int i, boolean z);

    void saveInfiniCheckPoint(CreationData creationData, String str, int i, Function0<Unit> function0);

    Dialog showRestoreWorkPopView(Activity activity, boolean z, DialogInterface.OnCancelListener onCancelListener);
}

package com.bytedance.android.live.room.share.summersinging;

import X.C0WW3;
import X.C1295704vQ;
import X.C21244117y8;
import X.InterfaceC1774330wAG;
import X.InterfaceC951550alC;
import Y.ACallableS56S0300000_22;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoShareLayoutViewHolder;
import com.bytedance.android.livesdk.share.PosterUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GroupPhotoShareLayoutViewHolder {
    public final InterfaceC951550alC LIZ;
    public ConstraintLayout LIZIZ;
    public boolean LIZJ;
    public Disposable LIZLLL;

    public GroupPhotoShareLayoutViewHolder(InterfaceC951550alC dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
    }

    public static void LIZ(final GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder, final Context context, final Function1 function1) {
        if (groupPhotoShareLayoutViewHolder.LIZJ) {
            ALogger.i("GroupPhotoShareLayoutViewHolder", "call trySaveImg when isn't isSaving");
            return;
        }
        groupPhotoShareLayoutViewHolder.LIZJ = true;
        final Function0 function0 = null;
        if (Build.VERSION.SDK_INT >= 33) {
            LIZIZ(groupPhotoShareLayoutViewHolder, context, function1, null);
            return;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0alB
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                ToastUtil.centerToast(R.string.__res_0x7f11999c);
                ALogger.e("GroupPhotoShareLayoutViewHolder", "request permissoin denied");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                this.LIZ.LIZJ = false;
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                GroupPhotoShareLayoutViewHolder.LIZIZ(this.LIZ, context, function1, function0);
            }
        }, null, TokenCert.Companion.with("bpea-live_group_photo_request_permission"), "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static final void LIZIZ(GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder, Context context, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        groupPhotoShareLayoutViewHolder.LIZLLL = Single.fromCallable(new ACallableS56S0300000_22(context, PosterUtils.captureView$default(groupPhotoShareLayoutViewHolder.LIZ.getCaptureView(), 0.0f, 2, null), groupPhotoShareLayoutViewHolder, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS245S0300000_22((Function1) function1, (Function1<? super String, Unit>) function0, (Function0<Unit>) groupPhotoShareLayoutViewHolder, (GroupPhotoShareLayoutViewHolder) 12), 40), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22((Function0) function0, (Function0<Unit>) groupPhotoShareLayoutViewHolder, (GroupPhotoShareLayoutViewHolder) 32), 40));
    }
}

package X;

import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupApi;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupApiRepo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.service.RelationService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS18S0300100_29;
import kotlin.jvm.internal.ALambdaS6S0400100_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376800lp5 extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public EnterF2fParams a;
    public Disposable b;
    public C1376850lpA c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Zk1(int i, long j) {
        String str;
        RelationService.INSTANCE.f2fService().f2fService();
        if (C1376750lp0.LIZ.LIZLLL("enter")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("api", "enter");
            eventMapBuilderNewBuilder.appendParam("error_code", i);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            EnterF2fParams enterF2fParams = this.a;
            if (enterF2fParams != null && enterF2fParams.isWordUiForHLG()) {
                str = "text";
            } else {
                str = "num";
            }
            eventMapBuilderNewBuilder.appendParam("type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_perf", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupEnterViewModel", "com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupEnterViewModel", "mobEnter", "(IJ)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(com.ss.android.ugc.aweme.im.face2face.group.api.F2fEnterGroupResponse r30, java.lang.Throwable r31, long r32) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1376800lp5.al1(com.ss.android.ugc.aweme.im.face2face.group.api.F2fEnterGroupResponse, java.lang.Throwable, long):void");
    }

    public final void Yk1(FragmentActivity context, C1376810lp6 param, Function2 function2, Function2 function22) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAccount().LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(platformAbility.getApplication().getApplicationContext(), platformAbility.getApplication().getApplicationContext().getString(R.string.__res_0x7f113be9), 0));
            function2.invoke(Boolean.FALSE, platformAbility.getApplication().getApplicationContext().getString(R.string.__res_0x7f113be9));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        C1376850lpA c1376850lpA = this.c;
        if (c1376850lpA != null) {
            c1376850lpA.LIZJ("enter_group");
        }
        F2fGroupApi f2fGroupApi = (F2fGroupApi) F2fGroupApiRepo.LIZ.getValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("longitude", Double.valueOf(param.LIZ));
        jsonObject.addProperty("latitude", Double.valueOf(param.LIZIZ));
        String str = param.LIZJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            String str3 = param.LIZJ;
            if (str3 == null) {
                str3 = "";
            }
            jsonObject.addProperty(MiPushCommandMessage.KEY_COMMAND, str3);
        }
        String str4 = param.LIZLLL;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            String str5 = param.LIZLLL;
            if (str5 != null) {
                str2 = str5;
            }
            jsonObject.addProperty("group_id", str2);
        }
        Integer num = param.LJ;
        if (num != null && num.intValue() >= 0) {
            jsonObject.addProperty("enter_type", String.valueOf(param.LJ));
        }
        String str6 = param.LJFF;
        if (str6 != null) {
            jsonObject.addProperty("enter_source", str6);
        }
        String str7 = param.LJI;
        if (str7 != null) {
            jsonObject.addProperty("task_id", str7);
        }
        PitayaTaskInfo pitayaTaskInfo = param.LJII;
        if (pitayaTaskInfo != null) {
            jsonObject.addProperty("task_id", pitayaTaskInfo.getTaskId());
            jsonObject.addProperty("task_token", pitayaTaskInfo.getTaskToken());
            jsonObject.addProperty("task_group", pitayaTaskInfo.getTaskGroupId());
        }
        String str8 = param.LJIIIIZZ;
        if (str8 != null) {
            jsonObject.addProperty("command_type", str8);
        }
        this.b = f2fGroupApi.enterGroup(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS6S0400100_29(this, (C1376800lp5) jCurrentTimeMillis, (long) function22, (Function2<? super Boolean, ? super String, Unit>) function2, (Function2<? super Boolean, ? super String, Unit>) context, (Context) 0), 82), new AConsumerS116S0100000_29((Function1) new ALambdaS18S0300100_29(this, (C1376800lp5) jCurrentTimeMillis, (long) context, (Context) function2, (Function2<? super Boolean, ? super String, Unit>) 2), 82));
    }
}

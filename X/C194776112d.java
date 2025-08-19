package X;

import Y.AObjectS4S0410000_1;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS31S0600000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.112d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194776112d {
    public static void LIZ(IMUser iMUser) {
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        String strConvertChineseToPinyinInitial = IMProxy.get().getContactService().convertChineseToPinyinInitial(UserNameUtils.LIZLLL(iMUser));
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = strConvertChineseToPinyinInitial.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        iMUser.setRemarkInitial(lowerCase);
        String lowerCase2 = IMProxy.get().getContactService().convertChineseToPinyin(UserNameUtils.LIZLLL(iMUser)).toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        iMUser.setRemarkPinyin(lowerCase2);
        String lowerCase3 = IMProxy.get().getContactService().convertChineseToPinyinInitial(iMUser.getContactName()).toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        iMUser.setContactNameInitial(lowerCase3);
        String lowerCase4 = IMProxy.get().getContactService().convertChineseToPinyin(iMUser.getContactName()).toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        iMUser.setContactNamePinyin(lowerCase4);
        String lowerCase5 = IMProxy.get().getContactService().convertChineseToPinyinInitial(iMUser.getNickName()).toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
        iMUser.setNickNameInitial(lowerCase5);
        String lowerCase6 = IMProxy.get().getContactService().convertChineseToPinyin(iMUser.getNickName()).toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
        iMUser.setNickNamePinyin(lowerCase6);
    }

    public static void LJ(NextLiveData nextLiveData, Function1 action) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Object objInvoke = null;
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            T value = nextLiveData.getValue();
            if (value != 0) {
                objInvoke = action.invoke(value);
            }
            nextLiveData.setValue(objInvoke);
            return;
        }
        T value2 = nextLiveData.getValue();
        if (value2 != 0) {
            objInvoke = action.invoke(value2);
        }
        nextLiveData.postValue(objInvoke);
    }

    public static void LIZJ(NextLiveData nextLiveData, LifecycleOwner owner, PropertyReference1Impl prop1, Function1 observer) {
        AFLambdaS451S0000000_38 equals = AFLambdaS451S0000000_38.get$arr$(6);
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ(nextLiveData, owner, new ALambdaS897S0100000_13((KProperty1) prop1, (KProperty1<Object, Object>) 181), true, equals, observer);
    }

    public static void LIZIZ(NextLiveData nextLiveData, LifecycleOwner owner, Function1 valueSelector, boolean z, Function2 equals, Function1 observer) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(observer, "observer");
        nextLiveData.observe(owner, new AObjectS4S0410000_1(valueSelector, observer, equals, z, 1));
    }

    public static void LIZLLL(NextLiveData nextLiveData, LifecycleOwner owner, KProperty1 prop1, KProperty1 prop2, KProperty1 prop3, KProperty1 prop4, KProperty1 prop5, KProperty1 prop6, Function6 observer) {
        AFLambdaS451S0000000_38 equals = AFLambdaS451S0000000_38.get$arr$(7);
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(prop6, "prop6");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ(nextLiveData, owner, new ALambdaS31S0600000_38(prop1, (KProperty1<Object, Object>) prop2, (KProperty1<Object, Object>) prop3, (KProperty1<Object, Object>) prop4, (KProperty1<Object, Object>) prop5, (KProperty1<Object, Object>) prop6, (KProperty1<Object, Object>) 0), true, equals, new ALambdaS922S0100000_38(observer, (Function6<Object, Object, Object, Object, Object, Object, Unit>) 517));
    }
}

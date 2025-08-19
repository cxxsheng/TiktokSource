package X;

import Y.AActionS591S0100000_30;
import Y.ACListenerS554S0100000_30;
import android.content.DialogInterface;
import android.graphics.Rect;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Completable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0oAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467060oAf {
    public static final PublishSubject<Unit> LIZ;
    public static final PublishSubject LIZIZ;

    static {
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        LIZIZ = publishSubjectCreate;
    }

    public static final boolean LJ() {
        Boolean value = new SettingKey<Boolean>() { // from class: X.0UnW
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static final boolean LJFF() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || !iInteractService.isEnableDanmuGameServerMerge()) {
            return false;
        }
        return true;
    }

    public static final C1466830oAI LIZLLL(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Map<String, ? extends C1466830oAI> value = new SSettingKey<Map<String, ? extends C1466830oAI>>() { // from class: X.0Fmm
            {
                new TypeToken<Map<String, ? extends C1466830oAI>>() { // from class: X.0Flc
                }.getType();
                MapsKt__MapsKt.emptyMap();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1466830oAI c1466830oAI = value.get(appId);
        if (c1466830oAI == null) {
            return C1466830oAI.LJ;
        }
        return c1466830oAI;
    }

    public static final boolean LJI(C1464280o6B c1464280o6B) {
        C1464300o6D c1464300o6DLJIILIIL;
        if (c1464280o6B != null && (c1464300o6DLJIILIIL = c1464280o6B.LJIILIIL()) != null && c1464300o6DLJIILIIL.LIZIZ() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(String str) {
        Boolean value = new SettingKey<Boolean>() { // from class: X.04Xj
            {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue();
        List<? extends String> value2 = new SettingKey<List<? extends String>>() { // from class: X.01ju
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        if (value.booleanValue()) {
            Intrinsics.checkNotNull(value2);
            if (!CollectionsKt___CollectionsKt.contains(value2, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final Rect LIZ(C1467120oAl containerSize, C1467120oAl contentRatio) {
        Intrinsics.checkNotNullParameter(containerSize, "containerSize");
        Intrinsics.checkNotNullParameter(contentRatio, "contentRatio");
        double dMin = Math.min(containerSize.LIZ / contentRatio.LIZ, containerSize.LIZIZ / contentRatio.LIZIZ);
        return C1467110oAk.LIZ(new C1467120oAl(MathKt__MathJVMKt.roundToInt(contentRatio.LIZ * dMin), MathKt__MathJVMKt.roundToInt(contentRatio.LIZIZ * dMin)), 0, containerSize.LIZIZ / 2, 10);
    }

    public static final Completable LIZIZ(Completable completable, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(completable, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Completable completableMergeArray = Completable.mergeArray(completable, Completable.complete().doOnComplete(new AActionS591S0100000_30((Function0) action, 12)));
        Intrinsics.checkNotNullExpressionValue(completableMergeArray, "mergeArray(...)");
        return completableMergeArray;
    }

    public static final LiveDialog LJII(C1464610o6i newEnv, int i, String message, boolean z, Function0<Unit> quit) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(quit, "quit");
        if (z) {
            LiveDialog.Builder builder = new LiveDialog.Builder(newEnv.LIZ, 4);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJ = false;
            c297850BfA.LJIIJJI = false;
            builder.LJI(i);
            builder.LIZ.LIZLLL = message;
            builder.LIZJ(0, "重新进入", new DialogInterface.OnClickListener() { // from class: X.0PMG
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                    C1467060oAf.LIZ.onNext(Unit.INSTANCE);
                }
            });
            builder.LIZJ(1, "退出玩法", new ACListenerS554S0100000_30(quit, 37));
            return builder.LJII();
        }
        LiveDialog.Builder builder2 = new LiveDialog.Builder(newEnv.LIZ, 4);
        C297850BfA c297850BfA2 = builder2.LIZ;
        c297850BfA2.LJIIJ = false;
        c297850BfA2.LJIIJJI = false;
        builder2.LJI(i);
        builder2.LIZ.LIZLLL = message;
        builder2.LIZJ(0, "退出玩法", new ACListenerS554S0100000_30(quit, 38));
        return builder2.LJII();
    }
}

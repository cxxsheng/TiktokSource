package X;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17P1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17P1 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final C17UM LIZIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C17P1.class, "_matchText", "get_matchText(Lcom/bytedance/android/livesdk/link/model/IBattleGetPanelAutoMatchInfo;)Lcom/bytedance/android/live/base/model/message/IText;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C17P1.class, "_newAnchorMatchText", "get_newAnchorMatchText(Lcom/bytedance/android/livesdk/link/model/IBattleGetPanelAutoMatchInfo;)Lcom/bytedance/android/live/base/model/message/IText;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        KProperty<Object>[] kPropertyArr = {mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = kPropertyArr;
        LIZIZ = new C17UM(new C17P3(kPropertyArr[0].getName()));
        new C17UM(new C17P3(kPropertyArr[1].getName()));
    }
}

package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20936216pZ {
    public static final C20936216pZ LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20936216pZ.class, "liveAnchorInteractVoteScoreRatio", "getLiveAnchorInteractVoteScoreRatio()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20936216pZ.class, "liveInteractVoteRuleLynxUrl", "getLiveInteractVoteRuleLynxUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20936216pZ.class, "pkVoteTestTime", "getPkVoteTestTime()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20936216pZ.class, "liveVoteSupportMulti", "getLiveVoteSupportMulti()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20936216pZ.class, "liveInteractVoteConfig", "getLiveInteractVoteConfig()Lcom/bytedance/android/live/revlink/impl/config/InteractVoteConfig;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20936216pZ.class, "liveMultiVoteTopicLynx", "getLiveMultiVoteTopicLynx()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        LIZIZ = kPropertyArr;
        LIZ = new C20936216pZ();
        C0Q60 c0q60 = new C0Q60("live_anchor_interact_vote_score_ratio", 30, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_interact_vote_rule_lynx_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Frevenue_pk_hybrid_douyin%2Fpages%2Fpk_vote_rule%2Ftemplate.js&gravity=bottom&type=popup&rate_height=305&radius=8&pull_down_close=1&pull_down_indicator_not_show=1", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q603 = new C0Q60("pk_vote_test_time_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_vote_support_multi", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_interact_vote_config", C21248617yr.LIZLLL(InterfaceC210262179t.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC210262179t.class)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_multi_vote_topic_lynx", C20936316pa.LIZ("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_contribution_lynx_douyin%2Fpages%2Fvote%2Ftemplate.js&gravity=bottom&type=popup&rate_height=363", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_contribution_lynx_huoshan%2Fpages%2Fvote%2Ftemplate.js&gravity=bottom&type=popup&rate_height=363", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_contribution_lynx_saas%2Fpages%2Fvote%2Ftemplate.js&gravity=bottom&type=popup&rate_height=363"), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }
}

package X;

import Y.AActionS602S0100000_43;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.188v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212786188v extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final Context b;
    public final LifecycleOwner c;
    public final C951570alE d;
    public final C951570alE e;
    public final CompositeDisposable f;
    public final C951570alE g;
    public final AnnouncementDataSource h;
    public int i;

    public void cl1() {
    }

    public abstract void el1(C289320BFn c289320BFn);

    public final InterfaceC1616790s4A<String> Zk1() {
        return (InterfaceC1616790s4A) this.g.LIZ(this, j[2]);
    }

    public final InterfaceC1162204Zt<C212785188u> al1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, j[0]);
    }

    public final void gl1() {
        InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = Zk1();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fec);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        interfaceC1616790s4AZk1.LIZ(strLJJIII);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractC212786188v.class, "topHintUiState", "getTopHintUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbstractC212786188v.class, "questionUiState", "getQuestionUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AbstractC212786188v.class, "showToast", "getShowToast()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public void dl1() {
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, ((C1758850vlI) ((InterfaceC1162304Zu) this.e.LIZ(this, j[1])).getValue()).LIZ);
    }

    public final void fl1(C289310BFm action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C289200BFb) {
            C189F.LJII(this.i, "", "notice_board", false, null);
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, al1().getValue().LIZLLL);
        } else {
            if (!(action instanceof C289210BFc)) {
                return;
            }
            C189F.LJII(this.i, "", "guide", false, null);
            dl1();
        }
    }

    public final void hl1(AnnouncementAnchorGetResponseV2 data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        int i2 = 0;
        if (C274870AjC.LIZJ(data.getQuestionUrl())) {
            i = 0;
        } else {
            i = 8;
        }
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) this.e.LIZ(this, j[1]);
        String questionUrl = data.getQuestionUrl();
        AnonymousClass1893 anonymousClass1893 = data.LJIIIIZZ;
        if (anonymousClass1893 != null) {
            i2 = anonymousClass1893.LIZLLL;
        }
        interfaceC1162304Zu.setValue(new C1758850vlI(bl1(i2, questionUrl), i));
    }

    public final void il1(AnnouncementAnchorGetResponseV2 data) {
        String str;
        String str2;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        AnonymousClass1893 anonymousClass1893 = data.LJIIIIZZ;
        if (anonymousClass1893 != null && Integer.valueOf(anonymousClass1893.LIZLLL) != null) {
            AnonymousClass1893 anonymousClass18932 = data.LJIIIIZZ;
            int i2 = 1;
            int i3 = 0;
            if (anonymousClass18932 == null || anonymousClass18932.LIZLLL != 0) {
                String str3 = null;
                if (anonymousClass18932 != null) {
                    str = anonymousClass18932.LIZ;
                } else {
                    str = null;
                }
                if (C274870AjC.LIZJ(str)) {
                    InterfaceC1162204Zt<C212785188u> interfaceC1162204ZtAl1 = al1();
                    AnonymousClass1893 anonymousClass18933 = data.LJIIIIZZ;
                    if (anonymousClass18933 == null || (str2 = anonymousClass18933.LIZ) == null) {
                        str2 = "";
                    }
                    if (anonymousClass18933 != null) {
                        i2 = anonymousClass18933.LIZIZ;
                    }
                    if (anonymousClass18933 != null) {
                        str3 = anonymousClass18933.LIZJ;
                        i = anonymousClass18933.LIZLLL;
                    } else {
                        i = 0;
                    }
                    String strBl1 = bl1(i, str3);
                    AnonymousClass1893 anonymousClass18934 = data.LJIIIIZZ;
                    if (anonymousClass18934 != null) {
                        i3 = anonymousClass18934.LIZLLL;
                    }
                    interfaceC1162204ZtAl1.setValue(new C212785188u(0, i2, i3, str2, strBl1, 96));
                    return;
                }
            }
        }
        al1().setValue(new C212785188u(8, 0, 0, null, null, 126));
    }

    public AbstractC212786188v(Context context, AnnounceBaseDialog lifeOwner) {
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.b = context;
        this.c = lifeOwner;
        this.d = C1606420rnR.LIZ(this, new C212785188u(0, 0, 0, null, null, NitaOptAB.OPEN_ALL), AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, new C1758850vlI(0), AFLambdaS390S0000000_32.get$arr$(332));
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        this.g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.h = AnnouncementDataSource.Companion.LIZJ(context);
        this.i = OpenAnnounceBaseConfig.LIZLLL.getError();
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 3)), compositeDisposable);
    }

    public final String bl1(int i, String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            return "";
        }
        String strLIZ = C189H.LIZ(Integer.valueOf(this.i));
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    str2 = "disable";
                }
            } else {
                str2 = "warning";
            }
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_from=");
        sb.append(strLIZ);
        sb.append("&status=");
        sb.append(str2);
        Uri uriBuild = builderBuildUpon.appendQueryParameter("url_query", StringBuilderCache.release(sb)).build();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("原来的是");
        sb2.append(str);
        sb2.append(",新的是");
        sb2.append(uriBuild);
        ALogger.i("clickSchema", StringBuilderCache.release(sb2));
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

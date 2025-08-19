package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.CommentLikeListView;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C872740Y5l extends C872770Y5o {
    public final Context LJIJJLI;
    public final View LJIL;
    public final ImageView LJJ;
    public final TextView LJJI;
    public final InterfaceC872790Y5q LJJIFFI;
    public final boolean LJJII;
    public final C0CXW LJJIII;
    public Long LJJIIJ;
    public String LJJIIJZLJL;
    public Integer LJJIIZ;
    public String LJJIIZI;
    public long LJJIJ;
    public int LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public CommentLikeListView LJJIL;

    @Override // X.C872770Y5o
    public final void LJIIJ() {
        this.LJJIJIL = false;
    }

    @Override // X.C872770Y5o
    public final boolean LJFF() {
        return this.LJJIJIIJIL;
    }

    private final void LIZ() {
        String strRelease;
        if (this.LJJI == null) {
            return;
        }
        if (this.LJJIJIIJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已选中，赞");
            sb.append((Object) this.LJJI.getText());
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 36190);
            sb2.append((Object) this.LJJI.getText());
            strRelease = StringBuilderCache.release(sb2);
        }
        C0HHR.LIZ(this.LJIL, strRelease);
    }

    @Override // X.C872770Y5o
    public final void LJIIIZ(CommentLikeListView commentLikeListView) {
        this.LJJIL = commentLikeListView;
    }

    @Override // X.C872770Y5o
    public final void LIZIZ(Aweme aweme) {
        long jLongValue;
        int iIntValue;
        TextView textView;
        if (!this.LJJII && !TextUtils.isEmpty(this.LJJIIJZLJL) && (textView = this.LJJI) != null) {
            textView.setText(this.LJJIIJZLJL);
        }
        Long l = this.LJJIIJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJJIJ = jLongValue;
        Integer num = this.LJJIIZ;
        boolean z = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJJIJIIJI = iIntValue;
        Integer num2 = this.LJJIIZ;
        if (num2 != null && num2.intValue() == 1) {
            z = true;
        }
        LJIILL(z);
        LIZ();
    }

    @Override // X.C872770Y5o
    public void LJIILL(boolean z) {
        this.LJJIJIIJIL = z;
        ImageView imageView = this.LIZ;
        if (imageView == null) {
            return;
        }
        imageView.setSelected(z);
        if (!this.LJJII) {
            TextView textView = this.LJJI;
            if (textView == null) {
                return;
            }
            if (z) {
                if (this.LJJIJIIJI == 1) {
                    textView.setText(LIZJ(this.LJJIJ));
                } else {
                    textView.setText(LIZJ(this.LJJIJ + 1));
                }
            } else if (this.LJJIJIIJI == 1) {
                textView.setText(LIZJ(this.LJJIJ - 1));
            } else {
                textView.setText(LIZJ(this.LJJIJ));
            }
        } else {
            CommentLikeListView commentLikeListView = this.LJJIL;
            if (commentLikeListView == null) {
                return;
            }
            if (z) {
                if (this.LJJIJIIJI == 1) {
                    commentLikeListView.LIZIZ(this.LJJIJ);
                } else {
                    commentLikeListView.LIZIZ(this.LJJIJ + 1);
                }
            } else if (this.LJJIJIIJI == 1) {
                commentLikeListView.LIZIZ(this.LJJIJ - 1);
            } else {
                commentLikeListView.LIZIZ(this.LJJIJ);
            }
        }
        LIZ();
    }

    @Override // X.C872770Y5o
    public final void LJIIIIZZ(long j, Aweme aweme) {
        Integer num;
        if (NetworkUtils.isNetworkAvailable(this.LJIJJLI) && (num = this.LJJIIZ) != null && num.intValue() == 0 && this.LJJIJLIJ && !this.LJJIJL && !PrivacyPermissionService.LIZIZ.LIZ(aweme) && !this.LJJIJIIJIL) {
            LJIILL(true);
            C0CXW c0cxw = this.LJJIII;
            if (c0cxw != null) {
                c0cxw.LIZ(1, "click_double_like", j, null);
            }
            LJIIL();
        }
    }

    @Override // X.C872770Y5o
    public final void LJIIJJI(View view, Aweme aweme) {
        Integer num;
        if (!this.LJJIJIIJIL && (num = this.LJJIIZ) != null && num.intValue() == 0) {
            if (this.LJJIJIL) {
                LJIIL();
                return;
            } else {
                LJIILJJIL(true);
                return;
            }
        }
        if (this.LJJIJIL) {
            LJIILIIL(view);
        } else {
            LJIILJJIL(false);
        }
    }

    @Override // X.C872770Y5o
    public final void LJII(final long j, final String eventFrom, String str, final Map map) {
        Map<String, String> linkedHashMap;
        Integer num;
        Integer num2;
        final String str2 = str;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        if (DiggNotCheckLoginExperiment.LJFF()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", this.LJJIIZI);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(this.LJJIIZI));
            AccountProxyService.showLogin(currentActivity, eventFrom, "click_like", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0Y5m
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LJII(j, eventFrom, str2, map);
                }
            });
            return;
        }
        LJIIJJI(this.LIZ, null);
        if (!NetworkUtils.isNetworkAvailable(this.LJIJJLI)) {
            DmtToast.makeNegativeToast(this.LJIJJLI, R.string.network_unavailable).show();
            return;
        }
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (str2 == null) {
            str2 = "";
        }
        if (this.LJIJJLI == null) {
            return;
        }
        boolean z = true;
        if (!this.LJJIJIIJIL && (num2 = this.LJJIIZ) != null && num2.intValue() == 0) {
            LJIILL(true);
            C0CXW c0cxw = this.LJJIII;
            if (c0cxw == null) {
                return;
            }
            c0cxw.LIZ(1, str2, j, linkedHashMap);
            return;
        }
        if (this.LJJIJIIJIL && ((num = this.LJJIIZ) == null || num.intValue() != 0)) {
            LJIILL(false);
            C0CXW c0cxw2 = this.LJJIII;
            if (c0cxw2 == null) {
                return;
            }
            c0cxw2.LIZ(0, str2, j, linkedHashMap);
            return;
        }
        Integer num3 = this.LJJIIZ;
        if (num3 == null || num3.intValue() != 1) {
            z = false;
        }
        this.LJJIJIIJIL = z;
        LJIILL(z);
    }

    public C872740Y5l(Context context, View view, ImageView imageView, TextView textView, C864630XpC c864630XpC, Integer num) {
        ViewGroup.LayoutParams layoutParams;
        super(context, imageView, textView, null, false);
        this.LJIJJLI = context;
        this.LJIL = view;
        this.LJJ = imageView;
        this.LJJI = textView;
        this.LJJIFFI = null;
        this.LJJII = false;
        this.LJJIII = c864630XpC;
        this.LJJIJIL = true;
        this.LJJIJLIJ = true;
        if (num != null && (layoutParams = imageView.getLayoutParams()) != null) {
            int iDip2Px = (int) UIUtils.dip2Px(context, layoutParams.height);
            layoutParams.width = iDip2Px;
            layoutParams.height = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }
}

package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553930qQm {
    public static final Bundle LIZJ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        Bundle bundle = new Bundle();
        if (awemeRawAd == null) {
            return bundle;
        }
        boolean z = !TextUtils.isEmpty(awemeRawAd.getLynxWebBottomButton());
        String lynxButtonUrl = awemeRawAd.getLynxButtonUrl();
        String lynxWebBottomButton = awemeRawAd.getLynxWebBottomButton();
        if ((TextUtils.isEmpty(lynxButtonUrl) || TextUtils.isEmpty(lynxWebBottomButton)) && (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) != null) {
            Iterator<AdLynxContainerModel> it = adLynxContainerModel.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AdLynxContainerModel next = it.next();
                if (next.getLynxType() == 3) {
                    z = !TextUtils.isEmpty(next.getLynxRawData());
                    lynxButtonUrl = next.getTemplateUrl();
                    lynxWebBottomButton = next.getLynxRawData();
                    break;
                }
            }
        }
        if (!TextUtils.isEmpty(lynxButtonUrl) && !TextUtils.isEmpty(lynxWebBottomButton)) {
            bundle.putBoolean("bundle_show_lynx_bottom_label", z);
            bundle.putString("bundle_lynx_bottom_label_template_url", lynxButtonUrl);
            bundle.putString("bundle_lynx_bottom_label_data", lynxWebBottomButton);
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(final String str) {
        int readHoldCount;
        int readHoldCount2;
        int i = 0;
        if (str != null && str.length() != 0) {
            ReentrantReadWriteLock reentrantReadWriteLock = C1554130qR6.LIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                C1554130qR6.LIZIZ.clear();
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    lock.lock();
                }
                writeLock.unlock();
                final int i4 = 0;
                Object obj = new Object(str, i4) { // from class: X.01PO
                    public final String LIZ;
                    public final String LIZIZ;
                    public final Integer LIZJ;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C01PO)) {
                            return false;
                        }
                        C01PO c01po = (C01PO) obj2;
                        return Intrinsics.areEqual(this.LIZ, c01po.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01po.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01po.LIZJ);
                    }

                    public final int hashCode() {
                        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                        Integer num = this.LIZJ;
                        return iHashCode + (num == null ? 0 : num.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DebugUrlMessage(url=");
                        sb.append(this.LIZ);
                        sb.append(", message=");
                        sb.append(this.LIZIZ);
                        sb.append(", type=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "url");
                        this.LIZ = str;
                        this.LIZIZ = "Jump directly to open the landing page";
                        this.LIZJ = i4;
                    }
                };
                ReentrantReadWriteLock reentrantReadWriteLock2 = C1554130qR6.LIZ;
                lock = reentrantReadWriteLock2.readLock();
                if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                    readHoldCount2 = reentrantReadWriteLock2.getReadHoldCount();
                    for (int i5 = 0; i5 < readHoldCount2; i5++) {
                        lock.unlock();
                    }
                } else {
                    readHoldCount2 = 0;
                }
                writeLock = reentrantReadWriteLock2.writeLock();
                writeLock.lock();
                try {
                    C1554130qR6.LIZIZ.add(obj);
                    while (true) {
                        LinkedList<C01PO> linkedList = C1554130qR6.LIZIZ;
                        if (linkedList.size() <= 10) {
                            break;
                        } else {
                            linkedList.removeFirst();
                        }
                    }
                } finally {
                    while (i < readHoldCount) {
                        lock.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
    }

    public static final String LIZIZ(AwemeRawAd awemeRawAd, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        C1554460qRd c1554460qRd = C1554460qRd.LIZ;
        Intrinsics.checkNotNull(builderBuildUpon);
        C1554120qR5 c1554120qR5 = new C1554120qR5();
        c1554120qR5.LIZ(awemeRawAd);
        c1554460qRd.LIZLLL(builderBuildUpon, c1554120qR5);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void LJ(Intent intent, String key, String str) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() > 0) {
            intent.putExtra(key, str);
        }
    }

    public static final void LJFF(Context context, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("is_lynx_landing_page", true);
        Uri uri = Uri.parse(str);
        if (uri.isHierarchical()) {
            bundle.putString("bundle_origin_url", uri.getQueryParameter("fallback_url"));
            if (TextUtils.equals(uri.getQueryParameter("async_layout"), ProfileManager.VERSION)) {
                bundle.putInt("lynx_preset_width_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824));
                bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(context) - StatusBarUtil.getStatusBarHeight(), 1073741824));
                bundle.putBoolean("preset_safe_point", true);
                bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
            }
        }
    }

    public static final void LJI(Context context, String schema, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        BulletService.createIBulletServicebyMonsterPlugin(false).open(context, schema, str, bundle, new C1526730piu(context));
    }

    public static final boolean LIZLLL(Context context, Bundle bundle, String webUrl, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        int i = -1;
        if (bundle != null) {
            i = bundle.getInt("bundle_app_ad_from", -1);
        }
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            iAdHybridServiceLIZ.LJII();
            IRiflePreRenderHandler iRiflePreRenderHandlerLIZ = C1545480qD9.LIZ.LIZ(webUrl);
            if (iRiflePreRenderHandlerLIZ != null && iRiflePreRenderHandlerLIZ.show() != null) {
                return true;
            }
        }
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null) {
            C1550360qL1 c1550360qL1 = new C1550360qL1(context);
            c1550360qL1.LIZIZ = webUrl;
            c1550360qL1.LIZJ = bundle;
            c1550360qL1.LJIIJ = z;
            if (i == 1 || i == 7) {
                c1550360qL1.LJIIJJI = new C1333870khq(context);
            }
            if (iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) != null) {
                return true;
            }
            return false;
        }
        return false;
    }
}

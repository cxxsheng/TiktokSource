package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarConfigs;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Y2T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y2T implements InterfaceC864560Xp5<SearchCardParams, C0Y2S> {
    @Override // X.InterfaceC864560Xp5
    public final C0Y2S LIZ(SearchCardParams searchCardParams) {
        List<SearchBottomBarConfigs.BottomBarConfig.Config> configList;
        String backgroundColor;
        String headerTextColor;
        String tailTextColor;
        String str;
        String strReplace$default;
        String str2;
        String strReplace$default2;
        String str3;
        SearchCardParams sourceModel = searchCardParams;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        Aweme aweme = sourceModel.f8617m;
        Object obj = null;
        if (aweme == null) {
            return null;
        }
        C0Y2R c0y2r = new C0Y2R(0);
        C863710Xni c863710Xni = sourceModel.f8618t;
        SearchPriorityModule.SearchEntry searchEntry = SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
        c863710Xni.getClass();
        Intrinsics.checkNotNullParameter(searchEntry, "searchEntry");
        SearchPriorityModule searchPriorityModule = c863710Xni.LIZ.get(searchEntry);
        if (searchPriorityModule != null) {
            int iPriority = searchPriorityModule.priority();
            String str4 = "";
            if (iPriority == SearchPriorityName.BOTTOM_BAR_MIX_ENTER.getPriority()) {
                c0y2r.LIZ = "mix_enter";
                c0y2r.LJFF = "合集";
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo != null && (str3 = mixInfo.mixName) != null) {
                    str4 = str3;
                }
                c0y2r.LJI = str4;
                c0y2r.LIZJ = Integer.valueOf(R.drawable.__res_0x7f082d1e);
                c0y2r.LJIIIIZZ = true;
            } else if (iPriority == SearchPriorityName.BOTTOM_BAR_PLAYLET_SEARCH.getPriority()) {
                c0y2r.LIZ = "playlet";
                if (C1694940u6D.LIZIZ(aweme.seriesInfo)) {
                    c0y2r.LJFF = "合集";
                    Fragment fragment = sourceModel.a.fragment();
                    SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                    if (seriesStructV2 != null) {
                        str2 = seriesStructV2.seriesName;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2) && fragment != null && str2 != null && (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str2, " ", "", false, 4, (Object) null)) != null) {
                        String string = fragment.getString(R.string.__res_0x7f117961);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String strReplace$default3 = StringsKt__StringsJVMKt.replace$default(strReplace$default2, string, "", false, 4, (Object) null);
                        if (strReplace$default3 != null) {
                            str4 = strReplace$default3;
                        }
                    }
                    c0y2r.LJI = str4;
                    c0y2r.LIZJ = Integer.valueOf(R.drawable.__res_0x7f082d1e);
                } else {
                    c0y2r.LJFF = "短剧";
                    Fragment fragment2 = sourceModel.a.fragment();
                    SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                    if (seriesStructV22 != null) {
                        str = seriesStructV22.seriesName;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str) && fragment2 != null && str != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, " ", "", false, 4, (Object) null)) != null) {
                        String string2 = fragment2.getString(R.string.__res_0x7f117962);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String strReplace$default4 = StringsKt__StringsJVMKt.replace$default(strReplace$default, string2, "", false, 4, (Object) null);
                        if (strReplace$default4 != null) {
                            str4 = strReplace$default4;
                        }
                    }
                    c0y2r.LJI = str4;
                    c0y2r.LIZJ = Integer.valueOf(R.drawable.__res_0x7f082c33);
                }
                c0y2r.LJIIIIZZ = true;
            } else {
                c0y2r.LIZ = "unknown";
            }
        }
        SearchBottomBarConfigs.BottomBarConfig bottomBarConfig = (SearchBottomBarConfigs.BottomBarConfig) SearchBottomBarConfigs.LIZIZ.getValue();
        if (bottomBarConfig != null && (configList = bottomBarConfig.getConfigList()) != null) {
            Iterator<T> it = configList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((SearchBottomBarConfigs.BottomBarConfig.Config) next).getConfigName(), c0y2r.LIZ)) {
                    obj = next;
                    break;
                }
            }
            SearchBottomBarConfigs.BottomBarConfig.Config config = (SearchBottomBarConfigs.BottomBarConfig.Config) obj;
            if (config != null) {
                if (sourceModel.u) {
                    backgroundColor = config.getNightBackgroundColor();
                } else {
                    backgroundColor = config.getBackgroundColor();
                }
                if (sourceModel.u) {
                    headerTextColor = config.getNightHeaderTextColor();
                } else {
                    headerTextColor = config.getHeaderTextColor();
                }
                if (sourceModel.u) {
                    tailTextColor = config.getNightTailTextColor();
                } else {
                    tailTextColor = config.getTailTextColor();
                }
                if (sourceModel.u) {
                    config.getNightBorderColor();
                } else {
                    config.getBorderColor();
                }
                return new C0Y2S(c0y2r, backgroundColor, headerTextColor, tailTextColor);
            }
        }
        return new C0Y2S(c0y2r, 30);
    }
}

package com.aweme.im.platform.host.business.duoshan;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface IDuoshanBizAbility {
    void LIZ(DuxTextView duxTextView, DuoshanViewBgSizeProxy duoshanViewBgSizeProxy);

    void LIZIZ(int i, View view);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DuoshanViewBgSizeProxy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DuoshanViewBgSizeProxy[] $VALUES;
        public static final DuoshanViewBgSizeProxy DEFAULT;
        public static final DuoshanViewBgSizeProxy SMALL;

        public static EnumEntries<DuoshanViewBgSizeProxy> getEntries() {
            return $ENTRIES;
        }

        public static DuoshanViewBgSizeProxy[] values() {
            return (DuoshanViewBgSizeProxy[]) $VALUES.clone();
        }

        static {
            DuoshanViewBgSizeProxy duoshanViewBgSizeProxy = new DuoshanViewBgSizeProxy("DEFAULT", 0);
            DEFAULT = duoshanViewBgSizeProxy;
            DuoshanViewBgSizeProxy duoshanViewBgSizeProxy2 = new DuoshanViewBgSizeProxy("SMALL", 1);
            SMALL = duoshanViewBgSizeProxy2;
            DuoshanViewBgSizeProxy[] duoshanViewBgSizeProxyArr = {duoshanViewBgSizeProxy, duoshanViewBgSizeProxy2};
            $VALUES = duoshanViewBgSizeProxyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(duoshanViewBgSizeProxyArr);
        }

        public static DuoshanViewBgSizeProxy valueOf(String str) {
            return (DuoshanViewBgSizeProxy) Enum.valueOf(DuoshanViewBgSizeProxy.class, str);
        }

        public DuoshanViewBgSizeProxy(String str, int i) {
        }
    }
}

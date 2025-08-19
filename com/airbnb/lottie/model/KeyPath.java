package com.airbnb.lottie.model;

import X.InterfaceC2366191Hd8;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes49.dex */
public class KeyPath {
    public final List<String> keys;
    public InterfaceC2366191Hd8 resolvedElement;

    public InterfaceC2366191Hd8 getResolvedElement() {
        return this.resolvedElement;
    }

    public String keysToString() {
        return this.keys.toString();
    }

    private boolean endsWithGlobstar() {
        return this.keys.get(r1.size() - 1).equals("**");
    }

    public String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyPath{keys=");
        sb.append(this.keys);
        sb.append(",resolved=");
        if (this.resolvedElement != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    private boolean isContainer(String str) {
        return "__container".equals(str);
    }

    public KeyPath resolve(InterfaceC2366191Hd8 interfaceC2366191Hd8) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.resolvedElement = interfaceC2366191Hd8;
        return keyPath;
    }

    public KeyPath(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    public KeyPath addKey(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.keys.add(str);
        return keyPath;
    }

    public KeyPath(KeyPath keyPath) {
        this.keys = new ArrayList(keyPath.keys);
        this.resolvedElement = keyPath.resolvedElement;
    }

    public int incrementDepthBy(String str, int i) {
        if (isContainer(str)) {
            return 0;
        }
        if (!this.keys.get(i).equals("**")) {
            return 1;
        }
        if (i == this.keys.size() - 1 || !this.keys.get(i + 1).equals(str)) {
            return 0;
        }
        return 2;
    }

    public boolean propagateToChildren(String str, int i) {
        if ("__container".equals(str) || i < this.keys.size() - 1 || this.keys.get(i).equals("**")) {
            return true;
        }
        return false;
    }

    public boolean matches(String str, int i) {
        if (isContainer(str)) {
            return true;
        }
        if (i >= this.keys.size()) {
            return false;
        }
        if (this.keys.get(i).equals(str) || this.keys.get(i).equals("**") || this.keys.get(i).equals("*")) {
            return true;
        }
        return false;
    }

    public boolean fullyResolvesTo(String str, int i) {
        boolean z;
        boolean z2;
        if (i >= this.keys.size()) {
            return false;
        }
        if (i == this.keys.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = this.keys.get(i);
        if (!str2.equals("**")) {
            if (!str2.equals(str) && !str2.equals("*")) {
                z2 = false;
            } else {
                z2 = true;
            }
            if ((!z && (i != this.keys.size() - 2 || !endsWithGlobstar())) || !z2) {
                return false;
            }
            return true;
        }
        if (z) {
            return true;
        }
        if (this.keys.get(i + 1).equals(str)) {
            if (i != this.keys.size() - 2 && (i != this.keys.size() - 3 || !endsWithGlobstar())) {
                return false;
            }
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.keys.size() - 1) {
            return false;
        }
        return this.keys.get(i2).equals(str);
    }
}

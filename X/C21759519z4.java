package X;

import android.util.Xml;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.19z4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21759519z4 {
    public static final HashMap LIZ(InputStream inputStream) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(inputStream, null);
        String[] strArr = new String[1];
        int eventType = xmlPullParserNewPullParser.getEventType();
        while (eventType != 2) {
            if (eventType != 3) {
                if (eventType != 4) {
                    eventType = xmlPullParserNewPullParser.next();
                    if (eventType == 1) {
                        throw new XmlPullParserException("Unexpected end of document");
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected text: ");
                    sb.append(xmlPullParserNewPullParser.getText());
                    throw new XmlPullParserException(StringBuilderCache.release(sb));
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unexpected end tag at: ");
                sb2.append(xmlPullParserNewPullParser.getName());
                throw new XmlPullParserException(StringBuilderCache.release(sb2));
            }
        }
        return (HashMap) LIZIZ(xmlPullParserNewPullParser, strArr);
    }

    public static final void LIZJ(Map map, OutputStream outputStream) throws Throwable {
        C21759419z3 c21759419z3 = new C21759419z3();
        c21759419z3.setOutput(outputStream, "utf-8");
        c21759419z3.startDocument(null, Boolean.TRUE);
        c21759419z3.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
        LIZLLL(map, null, c21759419z3);
        c21759419z3.flush();
    }

    public static final Object LIZIZ(XmlPullParser xmlPullParser, String[] strArr) throws XmlPullParserException, IOException, NumberFormatException {
        int next;
        Object objValueOf = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String name = xmlPullParser.getName();
        int i = 2;
        if (!name.equals("null")) {
            if (name.equals("string")) {
                String strRelease = "";
                while (true) {
                    int next2 = xmlPullParser.next();
                    if (next2 != 1) {
                        if (next2 == 3) {
                            if (xmlPullParser.getName().equals("string")) {
                                strArr[0] = attributeValue;
                                return strRelease;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unexpected end tag in <string>: ");
                            sb.append(xmlPullParser.getName());
                            throw new XmlPullParserException(StringBuilderCache.release(sb));
                        }
                        if (next2 == 4) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(xmlPullParser.getText());
                            strRelease = StringBuilderCache.release(sb2);
                        } else if (next2 == 2) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Unexpected start tag in <string>: ");
                            sb3.append(xmlPullParser.getName());
                            throw new XmlPullParserException(StringBuilderCache.release(sb3));
                        }
                    } else {
                        throw new XmlPullParserException("Unexpected end of document in <string>");
                    }
                }
            } else if (name.equals("int")) {
                objValueOf = Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, "value")));
            } else if (name.equals("long")) {
                objValueOf = Long.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("float")) {
                objValueOf = Float.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("double")) {
                objValueOf = Double.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("boolean")) {
                objValueOf = Boolean.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("int-array")) {
                xmlPullParser.next();
                try {
                    int[] iArr = new int[Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"))];
                    int eventType = xmlPullParser.getEventType();
                    int i2 = 0;
                    while (true) {
                        if (eventType == i) {
                            if (xmlPullParser.getName().equals("item")) {
                                try {
                                    iArr[i2] = Integer.parseInt(xmlPullParser.getAttributeValue(null, "value"));
                                } catch (NullPointerException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.xm", "reathi1int3arxm", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    throw new XmlPullParserException("Need value attribute in item");
                                } catch (NumberFormatException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sp.xm", "reathi1int3arxm", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                    throw new XmlPullParserException("Not a number in value attribute in item");
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Expected item tag at: ");
                                sb4.append(xmlPullParser.getName());
                                throw new XmlPullParserException(StringBuilderCache.release(sb4));
                            }
                        } else if (eventType == 3) {
                            if (xmlPullParser.getName().equals("int-array")) {
                                strArr[0] = attributeValue;
                                return iArr;
                            }
                            if (xmlPullParser.getName().equals("item")) {
                                i2++;
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("Expected ");
                                sb5.append("int-array");
                                sb5.append(" end tag at: ");
                                sb5.append(xmlPullParser.getName());
                                throw new XmlPullParserException(StringBuilderCache.release(sb5));
                            }
                        }
                        eventType = xmlPullParser.next();
                        if (eventType != 1) {
                            i = 2;
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("Document ended before ");
                            sb6.append("int-array");
                            sb6.append(" end tag");
                            throw new XmlPullParserException(StringBuilderCache.release(sb6));
                        }
                    }
                } catch (NullPointerException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sp.xm", "reathi1int3arxm", "java/lang/NullPointerException", ProfileManager.VERSION);
                    throw new XmlPullParserException("Need num attribute in byte-array");
                } catch (NumberFormatException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sp.xm", "reathi1int3arxm", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new XmlPullParserException("Not a number in num attribute in byte-array");
                }
            } else {
                if (name.equals("map")) {
                    xmlPullParser.next();
                    HashMap map = new HashMap();
                    int eventType2 = xmlPullParser.getEventType();
                    do {
                        if (eventType2 == 2) {
                            Object objLIZIZ = LIZIZ(xmlPullParser, strArr);
                            String str = strArr[0];
                            if (str != null) {
                                map.put(str, objLIZIZ);
                            } else {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("Map value without name attribute: ");
                                sb7.append(xmlPullParser.getName());
                                throw new XmlPullParserException(StringBuilderCache.release(sb7));
                            }
                        } else if (eventType2 == 3) {
                            if (xmlPullParser.getName().equals("map")) {
                                strArr[0] = attributeValue;
                                return map;
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("Expected ");
                            sb8.append("map");
                            sb8.append(" end tag at: ");
                            sb8.append(xmlPullParser.getName());
                            throw new XmlPullParserException(StringBuilderCache.release(sb8));
                        }
                        eventType2 = xmlPullParser.next();
                    } while (eventType2 != 1);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("Document ended before ");
                    sb9.append("map");
                    sb9.append(" end tag");
                    throw new XmlPullParserException(StringBuilderCache.release(sb9));
                }
                if (name.equals("list")) {
                    xmlPullParser.next();
                    ArrayList arrayList = new ArrayList();
                    int eventType3 = xmlPullParser.getEventType();
                    do {
                        if (eventType3 == 2) {
                            arrayList.add(LIZIZ(xmlPullParser, strArr));
                        } else if (eventType3 == 3) {
                            if (xmlPullParser.getName().equals("list")) {
                                strArr[0] = attributeValue;
                                return arrayList;
                            }
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("Expected ");
                            sb10.append("list");
                            sb10.append(" end tag at: ");
                            sb10.append(xmlPullParser.getName());
                            throw new XmlPullParserException(StringBuilderCache.release(sb10));
                        }
                        eventType3 = xmlPullParser.next();
                    } while (eventType3 != 1);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("Document ended before ");
                    sb11.append("list");
                    sb11.append(" end tag");
                    throw new XmlPullParserException(StringBuilderCache.release(sb11));
                }
                if (name.equals("set")) {
                    xmlPullParser.next();
                    HashSet hashSet = new HashSet();
                    int eventType4 = xmlPullParser.getEventType();
                    do {
                        if (eventType4 == 2) {
                            hashSet.add(LIZIZ(xmlPullParser, strArr));
                        } else if (eventType4 == 3) {
                            if (xmlPullParser.getName().equals("set")) {
                                strArr[0] = attributeValue;
                                return hashSet;
                            }
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("Expected ");
                            sb12.append("set");
                            sb12.append(" end tag at: ");
                            sb12.append(xmlPullParser.getName());
                            throw new XmlPullParserException(StringBuilderCache.release(sb12));
                        }
                        eventType4 = xmlPullParser.next();
                    } while (eventType4 != 1);
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("Document ended before ");
                    sb13.append("set");
                    sb13.append(" end tag");
                    throw new XmlPullParserException(StringBuilderCache.release(sb13));
                }
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append("Unknown tag: ");
                sb14.append(name);
                throw new XmlPullParserException(StringBuilderCache.release(sb14));
            }
        }
        do {
            next = xmlPullParser.next();
            if (next != 1) {
                if (next == 3) {
                    if (xmlPullParser.getName().equals(name)) {
                        strArr[0] = attributeValue;
                        return objValueOf;
                    }
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("Unexpected end tag in <");
                    sb15.append(name);
                    sb15.append(">: ");
                    sb15.append(xmlPullParser.getName());
                    throw new XmlPullParserException(StringBuilderCache.release(sb15));
                }
                if (next == 4) {
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("Unexpected text in <");
                    sb16.append(name);
                    sb16.append(">: ");
                    sb16.append(xmlPullParser.getName());
                    throw new XmlPullParserException(StringBuilderCache.release(sb16));
                }
            } else {
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append("Unexpected end of document in <");
                sb17.append(name);
                sb17.append(">");
                throw new XmlPullParserException(StringBuilderCache.release(sb17));
            }
        } while (next != 2);
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("Unexpected start tag in <");
        sb18.append(name);
        sb18.append(">: ");
        sb18.append(xmlPullParser.getName());
        throw new XmlPullParserException(StringBuilderCache.release(sb18));
    }

    public static final void LIZLLL(Map map, String str, C21759419z3 c21759419z3) throws IOException {
        if (map == null) {
            c21759419z3.startTag(null, "null");
            c21759419z3.endTag(null, "null");
            return;
        }
        c21759419z3.startTag(null, "map");
        if (str != null) {
            c21759419z3.attribute(null, "name", str);
        }
        for (Map.Entry entry : map.entrySet()) {
            LJ(entry.getValue(), (String) entry.getKey(), c21759419z3);
        }
        c21759419z3.endTag(null, "map");
    }

    public static final void LJ(Object obj, String str, C21759419z3 c21759419z3) throws IOException {
        int i;
        int i2;
        String str2;
        if (obj == null) {
            c21759419z3.startTag(null, "null");
            if (str != null) {
                c21759419z3.attribute(null, "name", str);
            }
            c21759419z3.endTag(null, "null");
            return;
        }
        if (obj instanceof String) {
            c21759419z3.startTag(null, "string");
            if (str != null) {
                c21759419z3.attribute(null, "name", str);
            }
            c21759419z3.text(obj.toString());
            c21759419z3.endTag(null, "string");
            return;
        }
        if (obj instanceof Integer) {
            str2 = "int";
        } else if (obj instanceof Long) {
            str2 = "long";
        } else if (obj instanceof Float) {
            str2 = "float";
        } else if (obj instanceof Double) {
            str2 = "double";
        } else if (obj instanceof Boolean) {
            str2 = "boolean";
        } else {
            int i3 = 0;
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                c21759419z3.startTag(null, "byte-array");
                if (str != null) {
                    c21759419z3.attribute(null, "name", str);
                }
                int length = bArr.length;
                c21759419z3.attribute(null, "num", Integer.toString(length));
                StringBuilder sb = new StringBuilder(bArr.length * 2);
                while (i3 < length) {
                    byte b = bArr[i3];
                    int i4 = b >> 4;
                    if (i4 >= 10) {
                        i = (i4 + 97) - 10;
                    } else {
                        i = i4 + 48;
                    }
                    sb.append(i);
                    int i5 = b & 255;
                    if (i5 >= 10) {
                        i2 = (i5 + 97) - 10;
                    } else {
                        i2 = i5 + 48;
                    }
                    sb.append(i2);
                    i3++;
                }
                c21759419z3.text(sb.toString());
                c21759419z3.endTag(null, "byte-array");
                return;
            }
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                c21759419z3.startTag(null, "int-array");
                if (str != null) {
                    c21759419z3.attribute(null, "name", str);
                }
                int length2 = iArr.length;
                c21759419z3.attribute(null, "num", Integer.toString(length2));
                while (i3 < length2) {
                    c21759419z3.startTag(null, "item");
                    c21759419z3.attribute(null, "value", Integer.toString(iArr[i3]));
                    c21759419z3.endTag(null, "item");
                    i3++;
                }
                c21759419z3.endTag(null, "int-array");
                return;
            }
            if (obj instanceof Map) {
                LIZLLL((Map) obj, str, c21759419z3);
                return;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                c21759419z3.startTag(null, "list");
                if (str != null) {
                    c21759419z3.attribute(null, "name", str);
                }
                int size = list.size();
                while (i3 < size) {
                    LJ(list.get(i3), null, c21759419z3);
                    i3++;
                }
                c21759419z3.endTag(null, "list");
                return;
            }
            if (obj instanceof Set) {
                Set set = (Set) obj;
                c21759419z3.startTag(null, "set");
                if (str != null) {
                    c21759419z3.attribute(null, "name", str);
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    LJ(it.next(), null, c21759419z3);
                }
                c21759419z3.endTag(null, "set");
                return;
            }
            if (obj instanceof CharSequence) {
                c21759419z3.startTag(null, "string");
                if (str != null) {
                    c21759419z3.attribute(null, "name", str);
                }
                c21759419z3.text(obj.toString());
                c21759419z3.endTag(null, "string");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("writeValueXml: unable to write value ");
            sb2.append(obj);
            throw new RuntimeException(StringBuilderCache.release(sb2));
        }
        c21759419z3.startTag(null, str2);
        if (str != null) {
            c21759419z3.attribute(null, "name", str);
        }
        c21759419z3.attribute(null, "value", obj.toString());
        c21759419z3.endTag(null, str2);
    }
}
